package ru.mirea.rag_backend.rag;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@ConditionalOnProperty(name = "app.rag.mode", havingValue = "stub", matchIfMissing = true)
public class StubRagClient implements RagClient {

    private static final Logger log = LoggerFactory.getLogger(StubRagClient.class);

    @Override
    public RagAnswer ask(String question, String mode) {
        String answer;
        if ("hint".equals(mode)) {
            answer = "Подсказка (заглушка): вспомни, как связаны обратная матрица и определитель.";
        } else {
            answer = "Ответ-заглушка на вопрос: «" + question + "». "
                    + "Настоящий ответ появится, когда подключим RAG-сервис.";
        }

        List<RagSource> sources = List.of(
                new RagSource(2L, 1, "Обратная матрица существует, только если определитель не равен нулю."),
                new RagSource(1L, 2, "Задачи на вычисление определителей.")
        );

        return new RagAnswer(answer, sources);
    }

    @Override
    public void ingest(Long materialId, Resource file) {
        log.info("Заглушка: материал {} не отправлен в RAG-сервис", materialId);
    }

    @Override
    public void delete(Long materialId) {
        log.info("Заглушка: материал {} не удален из RAG-сервиса", materialId);
    }
}