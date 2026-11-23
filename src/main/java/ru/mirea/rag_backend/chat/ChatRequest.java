package ru.mirea.rag_backend.chat;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record ChatRequest(
        @NotBlank(message = "вопрос не может быть пустым")
        String question,

        @Pattern(regexp = "explain|hint", message = "режим должен быть explain или hint")
        String mode
) {
}