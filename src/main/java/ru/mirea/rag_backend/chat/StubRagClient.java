package ru.mirea.rag_backend.chat;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class StubRagClient implements RagClient {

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
}