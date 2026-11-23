package ru.mirea.rag_backend.chat;

import java.util.List;

public record ChatResponse(String answer, List<ChatSource> sources) {
}