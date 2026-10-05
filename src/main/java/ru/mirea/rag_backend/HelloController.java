package ru.mirea.rag_backend;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/hello")
    public String hello() {
        return "Приветик";
    }

    @GetMapping("/api/materials/demo")
    public Material demo() {
        return new Material(1, "Методичка по интегралам", "Интегралы");
    }

    record Material(long id, String title, String topic) {}
}
