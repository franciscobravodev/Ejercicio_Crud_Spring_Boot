package org.franciscobravo._proyectogestornotas.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.franciscobravo._proyectogestornotas.model.entities.Note;
import org.franciscobravo._proyectogestornotas.service.NoteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Validated
@RestController
@RequestMapping("/api/v1/notes")
public class NoteController {

    private final NoteService noteService;

    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }

    @GetMapping
    public ResponseEntity<List<Note>> findAll() {
        return ResponseEntity.ok(noteService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Note>findById(@PathVariable @Positive(message = "El id debe ser un numero positivo") Long id){
        return  ResponseEntity.ok(noteService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Note> create(@Valid @RequestBody Note note) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(noteService.create(note));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @Positive Long id) {
        noteService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Note> update(
            @PathVariable @Positive Long id,
            @Valid  @RequestBody Note note) {

        return ResponseEntity.ok(noteService.update(id, note));
    }
}
