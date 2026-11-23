package ru.mirea.rag_backend.chat;

import org.springframework.stereotype.Service;
import ru.mirea.rag_backend.material.Material;
import ru.mirea.rag_backend.material.MaterialRepository;
import ru.mirea.rag_backend.rag.RagAnswer;
import ru.mirea.rag_backend.rag.RagClient;
import ru.mirea.rag_backend.rag.RagSource;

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
        String mode = request.mode() == null ? "explain" : request.mode();
        RagAnswer ragAnswer = ragClient.ask(request.question(), mode);

        List<RagSource> ragSources = ragAnswer.sources() == null ? List.of() : ragAnswer.sources();
        List<ChatSource> sources = new ArrayList<>();
        for (RagSource ragSource : ragSources) {
            Optional<Material> material = materialRepository.findById(ragSource.materialId());
            if (material.isPresent()) {
                sources.add(new ChatSource(
                        material.get().getId(),
                        material.get().getTitle(),
                        ragSource.page(),
                        ragSource.fragment()));
            }
        }

        String answer = ragAnswer.answer();
        if (answer == null || answer.isBlank()) {
            answer = sources.isEmpty()
                    ? "В материалах кафедры не нашлось ответа на этот вопрос."
                    : "Вот подходящие фрагменты из материалов кафедры:";
        }

        return new ChatResponse(answer, sources);
    }
}