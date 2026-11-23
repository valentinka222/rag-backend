package ru.mirea.rag_backend.error;

public class RagUnavailableException extends RuntimeException {

    public RagUnavailableException(String message) {
        super(message);
    }
}