package com.notesapp.service;

import com.notesapp.model.Note;
import com.notesapp.model.User;
import com.notesapp.repository.NoteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class NoteService {
    
    private final NoteRepository noteRepository;
    private final UserService userService;
    
    /**
     * Create a new note
     * @param note Note object
     * @param userId User ID
     * @return Created note
     */
    public Note createNote(Note note, Long userId) {
        log.info("Creating new note for user ID: {}", userId);
        
        User user = userService.getUserById(userId);
        note.setUser(user);
        
        Note savedNote = noteRepository.save(note);
        log.info("Note created successfully with ID: {}", savedNote.getNoteId());
        return savedNote;
    }
    
    /**
     * Get all notes
     * @return List of all notes
     */
    @Transactional(readOnly = true)
    public List<Note> getAllNotes() {
        log.info("Fetching all notes");
        return noteRepository.findAll();
    }
    
    /**
     * Get note by ID
     * @param noteId Note ID
     * @return Note object
     */
    @Transactional(readOnly = true)
    public Note getNoteById(Long noteId) {
        log.info("Fetching note with ID: {}", noteId);
        return noteRepository.findById(noteId)
                .orElseThrow(() -> new RuntimeException("Note not found with ID: " + noteId));
    }
    
    /**
     * Get all notes by user ID
     * @param userId User ID
     * @return List of notes
     */
    @Transactional(readOnly = true)
    public List<Note> getNotesByUserId(Long userId) {
        log.info("Fetching notes for user ID: {}", userId);
        return noteRepository.findByUserUserIdOrderByCreatedAtDesc(userId);
    }
    
    /**
     * Get notes by category
     * @param category Category name
     * @return List of notes
     */
    @Transactional(readOnly = true)
    public List<Note> getNotesByCategory(String category) {
        log.info("Fetching notes for category: {}", category);
        return noteRepository.findByCategory(category);
    }
    
    /**
     * Search notes by title or category
     * @param keyword Search keyword
     * @return List of notes
     */
    @Transactional(readOnly = true)
    public List<Note> searchNotes(String keyword) {
        log.info("Searching notes with keyword: {}", keyword);
        return noteRepository.searchByTitleOrCategory(keyword, keyword);
    }
    
    /**
     * Get recent notes
     * @return List of recent notes
     */
    @Transactional(readOnly = true)
    public List<Note> getRecentNotes() {
        log.info("Fetching recent notes");
        List<Note> notes = noteRepository.findRecentNotes();
        return notes.size() > 10 ? notes.subList(0, 10) : notes;
    }
    
    /**
     * Get notes created after a specific date
     * @param date Date threshold
     * @return List of notes
     */
    @Transactional(readOnly = true)
    public List<Note> getNotesAfterDate(LocalDateTime date) {
        log.info("Fetching notes created after: {}", date);
        return noteRepository.findByCreatedAtAfter(date);
    }
    
    /**
     * Update note
     * @param noteId Note ID
     * @param noteDetails Updated note details
     * @return Updated note
     */
    public Note updateNote(Long noteId, Note noteDetails) {
        log.info("Updating note with ID: {}", noteId);
        
        Note note = getNoteById(noteId);
        
        note.setTitle(noteDetails.getTitle());
        note.setContent(noteDetails.getContent());
        note.setCategory(noteDetails.getCategory());
        
        Note updatedNote = noteRepository.save(note);
        log.info("Note updated successfully with ID: {}", updatedNote.getNoteId());
        return updatedNote;
    }
    
    /**
     * Delete note
     * @param noteId Note ID
     */
    public void deleteNote(Long noteId) {
        log.info("Deleting note with ID: {}", noteId);
        
        Note note = getNoteById(noteId);
        noteRepository.delete(note);
        
        log.info("Note deleted successfully with ID: {}", noteId);
    }
}

