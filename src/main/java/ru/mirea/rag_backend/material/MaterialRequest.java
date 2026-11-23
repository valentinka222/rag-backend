package ru.mirea.rag_backend.material;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record MaterialRequest(
        @NotBlank(message = "название обязательно")
        @Size(max = 255, message = "название не длиннее 255 символов")
        String title,

        @NotBlank(message = "предмет обязателен")
        String subject,

        String topic,

        @NotNull(message = "тип обязателен")
        MaterialType type,

        String description,
        String videoUrl
) {
}