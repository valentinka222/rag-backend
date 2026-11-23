package ru.mirea.rag_backend.rag;

import java.util.List;

public record RagAnswer(String answer, List<RagSource> sources) {
}