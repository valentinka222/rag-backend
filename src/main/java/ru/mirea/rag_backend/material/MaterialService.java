package ru.mirea.rag_backend.material;

import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ru.mirea.rag_backend.error.BadRequestException;
import ru.mirea.rag_backend.error.NotFoundException;
import ru.mirea.rag_backend.rag.RagClient;
import ru.mirea.rag_backend.storage.FileStorageService;

import java.util.List;

@Service
public class MaterialService {

    private final MaterialRepository repository;
    private final FileStorageService storage;
    private final RagClient ragClient;

    public MaterialService(MaterialRepository repository, FileStorageService storage, RagClient ragClient) {
        this.repository = repository;
        this.storage = storage;
        this.ragClient = ragClient;
    }

    public List<Material> getAll(String search) {
        if (search == null || search.isBlank()) {
            return repository.findAll();
        }
        return repository.findByTitleContainingIgnoreCase(search);
    }

    public Material getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Материал " + id + " не найден"));
    }

    public Material create(MaterialRequest request) {
        Material material = new Material(request.title(), request.subject(), request.topic(),
                request.type(), request.description(), request.videoUrl());
        return repository.save(material);
    }

    public void delete(Long id) {
        Material material = getById(id);
        ragClient.delete(id);
        if (material.getFileName() != null) {
            storage.delete(material.getFileName());
        }
        repository.deleteById(id);
    }

    public Material attachFile(Long id, MultipartFile file) {
        if (file.isEmpty()) {
            throw new BadRequestException("Файл пустой");
        }
        String originalName = file.getOriginalFilename();
        if (originalName == null || !originalName.toLowerCase().endsWith(".pdf")) {
            throw new BadRequestException("Можно загрузить только PDF-файл");
        }

        Material material = getById(id);
        String fileName = id + ".pdf";
        storage.save(fileName, file);
        material.setFileName(fileName);
        Material saved = repository.save(material);

        ragClient.ingest(id, storage.load(fileName));
        return saved;
    }

    public Resource getFile(Long id) {
        Material material = getById(id);
        if (material.getFileName() == null) {
            throw new NotFoundException("У материала " + id + " нет файла");
        }
        return storage.load(material.getFileName());
    }
}