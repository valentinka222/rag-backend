package ru.mirea.rag_backend.material;

import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class MaterialRepository {

    private final Map<Long, Material> storage = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public MaterialRepository() {
        save(new Material(null, "Методичка по интегралам", "Математический анализ",
                "Интегралы", MaterialType.GUIDE, "Неопределённый и определённый интеграл", null));
        save(new Material(null, "Лекция: производная", "Математический анализ",
                "Производные", MaterialType.LECTURE, "Определение и правила дифференцирования", null));
    }

    public List<Material> findAll() {
        return new ArrayList<>(storage.values());
    }

    public Optional<Material> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    public Material save(Material material) {
        Material saved = material.id() == null ? material.withId(nextId.getAndIncrement()) : material;
        storage.put(saved.id(), saved);
        return saved;
    }

    public boolean deleteById(Long id) {
        return storage.remove(id) != null;
    }
}