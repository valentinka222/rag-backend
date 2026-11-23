package ru.mirea.rag_backend.material;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Tag(name = "Материалы", description = "Каталог учебных материалов")
@RestController
@RequestMapping("/api/materials")
public class MaterialController {

    private final MaterialService service;

    public MaterialController(MaterialService service) {
        this.service = service;
    }

    @Operation(summary = "Список материалов", description = "Без параметра search - все материалы, с ним - поиск по названию")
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
    @SecurityRequirement(name = "basicAuth")
    public Material create(@Valid @RequestBody MaterialRequest request) {
        return service.create(request);
    }

    @Operation(summary = "Удалить материал")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @SecurityRequirement(name = "basicAuth")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @Operation(summary = "Загрузить PDF к материалу", description = "Заменяет файл, если он уже был")
    @PostMapping(value = "/{id}/file", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @SecurityRequirement(name = "basicAuth")
    public Material uploadFile(@PathVariable Long id, @RequestParam("file") MultipartFile file) {
        return service.attachFile(id, file);
    }

    @Operation(summary = "Открыть PDF материала")
    @GetMapping("/{id}/file")
    public ResponseEntity<Resource> getFile(@PathVariable Long id) {
        Resource file = service.getFile(id);
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"material-" + id + ".pdf\"")
                .body(file);
    }
}