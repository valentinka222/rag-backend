package ru.mirea.rag_backend.chat;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import ru.mirea.rag_backend.material.Material;
import ru.mirea.rag_backend.material.MaterialRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ChatService {

    private final RagClient ragClient;
    private final MaterialRepository materialRepository;

    public ChatService(RagClient ragClient, MaterialRepository materialRepository) {
        this.ragClient = ragClient;
        this.materialRepository = materialRepository;
    }

    public ChatResponse ask(ChatRequest request) {
        if (request.question() == null || request.question().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Вопрос не может быть пустым");
        }

        String mode = request.mode() == null ? "explain" : request.mode();
        RagAnswer ragAnswer = ragClient.ask(request.question(), mode);

        List<ChatSource> sources = new ArrayList<>();
        for (RagSource ragSource : ragAnswer.sources()) {
            Optional<Material> material = materialRepository.findById(ragSource.materialId());
            if (material.isPresent()) {
                sources.add(new ChatSource(
                        material.get().getId(),
                        material.get().getTitle(),
                        ragSource.page(),
                        ragSource.fragment()));
            }
        }

        return new ChatResponse(ragAnswer.answer(), sources);
    }
}