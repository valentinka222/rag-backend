package ru.mirea.rag_backend.material;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class MaterialService {

    private final MaterialRepository repository;

    public MaterialService(MaterialRepository repository) {
        this.repository = repository;
    }

    public List<Material> getAll(String search) {
        if (search == null || search.isBlank()) {
            return repository.findAll();
        }
        return repository.findByTitleContainingIgnoreCase(search);
    }

    public Material getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Материал " + id + " не найден"));
    }

    public Material create(MaterialRequest request) {
        Material material = new Material(request.title(), request.subject(), request.topic(),
                request.type(), request.description(), request.videoUrl());
        return repository.save(material);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Материал " + id + " не найден");
        }
        repository.deleteById(id);
    }
}