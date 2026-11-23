package ru.mirea.rag_backend.rag;

import org.springframework.core.io.Resource;

public interface RagClient {

    RagAnswer ask(String question, String mode);

    void ingest(Long materialId, Resource file);

    void delete(Long materialId);
}