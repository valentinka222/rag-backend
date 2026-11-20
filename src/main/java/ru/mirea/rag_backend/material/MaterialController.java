package ru.mirea.rag_backend.material;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Материалы", description = "Каталог учебных материалов")
@RestController
@RequestMapping("/api/materials")
public class MaterialController {

    private final MaterialService service;

    public MaterialController(MaterialService service) {
        this.service = service;
    }

    @Operation(summary = "Список материалов", description = "Без параметра search — все материалы, с ним — поиск по названию")
    @GetMapping
    public List<Material> getAll(@RequestParam(required = false) String search) {
        return service.getAll(search);
    }

    @Operation(summary = "Материал по id")
    @GetMapping("/{id}")
    public Material getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @Operation(summary = "Добавить материал")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Material create(@Valid @RequestBody MaterialRequest request) {
        return service.create(request);
    }

    @Operation(summary = "Удалить материал")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}