package org.franciscobravo._proyectogestornotas.service;
import org.franciscobravo._proyectogestornotas.model.entities.Note;
import java.util.List;
public interface NoteService {
    List<Note>findAll();
    Note findById(Long id);
    Note create(Note note);
    void deleteById (Long id);
    Note update (Long id, Note note);
}
