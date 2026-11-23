package ru.mirea.rag_backend.rag;

import com.fasterxml.jackson.annotation.JsonProperty;

public record RagSource(
        @JsonProperty("material_id") Long materialId,
        Integer page,
        String fragment
) {
}