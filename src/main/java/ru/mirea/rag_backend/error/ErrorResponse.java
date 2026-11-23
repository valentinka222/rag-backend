package ru.mirea.rag_backend.error;

public record ErrorResponse(int status, String error, String message,
                            String path, String timestamp) {
}
