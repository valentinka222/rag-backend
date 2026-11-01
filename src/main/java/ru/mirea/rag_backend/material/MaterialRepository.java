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
        save(new Material(null, "Методичка: матрицы и определители", "Линейная алгебра",
                "Матрицы", MaterialType.GUIDE, "Операции над матрицами, вычисление определителей", null));
        save(new Material(null, "Лекция: системы линейных уравнений", "Линейная алгебра",
                "СЛАУ", MaterialType.LECTURE, "Метод Гаусса и правило Крамера", null));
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