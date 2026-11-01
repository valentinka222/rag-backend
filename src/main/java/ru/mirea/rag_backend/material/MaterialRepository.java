package ru.mirea.rag_backend.material;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MaterialRepository extends JpaRepository<Material, Long> {

    List<Material> findByTitleContainingIgnoreCase(String text);
}