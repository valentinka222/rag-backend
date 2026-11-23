package ru.mirea.rag_backend.material;

import jakarta.persistence.*;

@Entity
@Table(name = "materials")
public class Material {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String subject;
    private String topic;

    @Enumerated(EnumType.STRING)
    private MaterialType type;

    private String description;
    private String videoUrl;
    private String fileName;

    protected Material() {
    }

    public Material(String title, String subject, String topic,
                    MaterialType type, String description, String videoUrl) {
        this.title = title;
        this.subject = subject;
        this.topic = topic;
        this.type = type;
        this.description = description;
        this.videoUrl = videoUrl;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getSubject() {
        return subject;
    }

    public String getTopic() {
        return topic;
    }

    public MaterialType getType() {
        return type;
    }

    public String getDescription() {
        return description;
    }

    public String getVideoUrl() {
        return videoUrl;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFileUrl() {
        return fileName == null ? null : "/api/materials/" + id + "/file";
    }
}