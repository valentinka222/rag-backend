package ru.mirea.rag_backend.chat;

import java.util.List;

public record RagAnswer(String answer, List<RagSource> sources) {
}