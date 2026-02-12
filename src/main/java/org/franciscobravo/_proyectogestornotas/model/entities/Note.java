package org.franciscobravo._proyectogestornotas.model.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "notes")
@JsonPropertyOrder({ "id", "title", "content", "createdAt", "version" }) // Define el orden aquí
public class Note {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "title debe ser requeridos")
    @Size(min = 1, max = 255)
    @Column(nullable = false, length = 255)
    @Pattern(regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$",
            message = "El título solo debe contener letras")
    private String title;

    @NotBlank(message = "content debe ser requerido")
    @Size(min = 1, max = 1000)
    @Column(nullable = false, length = 1000)
    @Pattern(regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$",
            message = "El content solo debe contener letras")
    private String content;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Version
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long version;

    @UpdateTimestamp//se actualiza automaticamente en cada put
    @Column(name = "updated_at", insertable = false)
    @JsonProperty
    private LocalDateTime updatedAt;

    // --- Normalización automática ---
    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
        normalizeFields();
    }

    @PreUpdate
    public void preUpdate() {
        normalizeFields();
    }

    private void normalizeFields() {
        if (title != null) {
            title = title.trim().toLowerCase();
        }
        if (content != null) {
            content = content.trim().toLowerCase();
        }
    }

    protected Note() {
    }

    public Note(String title, String content) {

        this.title = title;
        this.content = content;

    }

    public Long getId() {
        return id;
    }

    protected void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Long getVersion() {
        return version;
    }

    protected void setVersion(Long version) {
        this.version = version;
    }

    @Override
    public String toString() {
        return "Note{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", content='" + content + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Note)) return false;
        return id != null && id.equals(((Note) o).id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
