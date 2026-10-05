package ru.mirea.rag_backend.material;

public record Material (
        Long id,
        String title,
        String subject,
        String topic,
        MaterialType type,
        String description,
        String videoUrl
) {
    public Material withId(Long newId) {
        return new Material(newId, title, subject, topic, type, description, videoUrl);
    }
}