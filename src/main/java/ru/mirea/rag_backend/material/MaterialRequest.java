package ru.mirea.rag_backend.material;

public record MaterialRequest (
    String title,
    String subject,
    String topic,
    MaterialType type,
    String description,
    String videoUrl
) {}