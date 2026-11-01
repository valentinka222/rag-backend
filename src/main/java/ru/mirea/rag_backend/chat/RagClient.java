package ru.mirea.rag_backend.chat;

public interface RagClient {

    RagAnswer ask(String question, String mode);
}