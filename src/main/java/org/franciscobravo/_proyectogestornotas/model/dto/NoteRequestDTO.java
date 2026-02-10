package org.franciscobravo._proyectogestornotas.model.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class NoteRequestDTO {

    @NotBlank(message = "title debe ser requerido")
    @Size(min = 1, max = 255)
    @Column(nullable = false, length = 255)
    private String title;

    @NotBlank(message = "content debe ser requerido")
    @Size(min = 1, max = 1000)
    @Column(nullable = false, length = 1000)
    private String content;
}
