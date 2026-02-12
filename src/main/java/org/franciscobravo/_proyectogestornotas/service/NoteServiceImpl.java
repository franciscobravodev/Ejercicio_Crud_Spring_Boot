package org.franciscobravo._proyectogestornotas.service;

import lombok.extern.slf4j.Slf4j;
import org.franciscobravo._proyectogestornotas.exception.NoteNotFoundException;
import org.franciscobravo._proyectogestornotas.model.entities.Note;
import org.franciscobravo._proyectogestornotas.repository.NoteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Slf4j //crea un log
@Service
public class NoteServiceImpl implements  NoteService {
    private  final NoteRepository noteRepository;

    public NoteServiceImpl(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    @Transactional(readOnly = true)
    @Override
    public List<Note> findAll() {
        log.info("Consultando todas las notas de la base de datos");
        return noteRepository.findAll();
    }

    @Transactional(readOnly = true)
    @Override
    public Note findById(Long id) {
        log.info("Buscando nota con ID: {}", id);
        return noteRepository.findById(id)
                .orElseThrow(()-> new NoteNotFoundException(id));
    }

    @Transactional
    @Override
    public Note create(Note note) {
        if (note == null) {
            throw new IllegalArgumentException("la nota no puede ser null");
        }
        log.info("Creando una nueva nota con título: {} y contenido: {}", note.getTitle(), note.getContent());

        return noteRepository.save(note);
    }

    @Transactional
    @Override
    public void deleteById(Long id) {
//        if (!noteRepository.existsById(id)){
//            throw  new NoteNotFoundException(id);
//        }
//        noteRepository.deleteById(id);
        Note note = findById(id);
        log.warn("Eliminando nota con ID: {}", id);
        noteRepository.delete(note);
    }

    @Transactional
    @Override
    public Note update(Long id, Note update) {

        if (update == null) {
            throw new IllegalArgumentException("Los datos de actualización no pueden ser null");
        }
        Note existing = findById(id);
        existing.setTitle(update.getTitle());
        existing.setContent(update.getContent());
        log.info("Actualizando nota con ID: {}", id);
        return noteRepository.save(existing);
    }
}
