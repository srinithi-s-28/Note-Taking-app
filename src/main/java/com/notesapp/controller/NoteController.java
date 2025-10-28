package com.notesapp.controller;

import com.notesapp.model.Note;
import com.notesapp.service.NoteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "*")
public class NoteController {
    
    private final NoteService noteService;
    
    /**
     * Create a new note
     * POST /api/notes?userId={userId}
     */
    @PostMapping
    public ResponseEntity<?> createNote(@Valid @RequestBody Note note, @RequestParam Long userId) {
        try {
            log.info("REST: Creating new note for user ID: {}", userId);
            Note createdNote = noteService.createNote(note, userId);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdNote);
        } catch (RuntimeException e) {
            log.error("Error creating note: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(createErrorResponse(e.getMessage()));
        }
    }
    
    /**
     * Get all notes
     * GET /api/notes
     */
    @GetMapping
    public ResponseEntity<List<Note>> getAllNotes(@RequestParam(required = false) Long userId) {
        if (userId != null) {
            log.info("REST: Fetching notes for user ID: {}", userId);
            List<Note> notes = noteService.getNotesByUserId(userId);
            return ResponseEntity.ok(notes);
        } else {
            log.info("REST: Fetching all notes");
            List<Note> notes = noteService.getAllNotes();
            return ResponseEntity.ok(notes);
        }
    }
    
    /**
     * Get note by ID
     * GET /api/notes/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getNoteById(@PathVariable Long id) {
        try {
            log.info("REST: Fetching note with ID: {}", id);
            Note note = noteService.getNoteById(id);
            return ResponseEntity.ok(note);
        } catch (RuntimeException e) {
            log.error("Error fetching note: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(createErrorResponse(e.getMessage()));
        }
    }
    
    /**
     * Update note (ADMIN ONLY)
     * PUT /api/notes/{id}
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> updateNote(@PathVariable Long id, @Valid @RequestBody Note noteDetails) {
        try {
            log.info("REST: Updating note with ID: {}", id);
            Note updatedNote = noteService.updateNote(id, noteDetails);
            return ResponseEntity.ok(updatedNote);
        } catch (RuntimeException e) {
            log.error("Error updating note: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(createErrorResponse(e.getMessage()));
        }
    }

    /**
     * Delete note (ADMIN ONLY)
     * DELETE /api/notes/{id}
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteNote(@PathVariable Long id) {
        try {
            log.info("REST: Deleting note with ID: {}", id);
            noteService.deleteNote(id);
            return ResponseEntity.ok(createSuccessResponse("Note deleted successfully"));
        } catch (RuntimeException e) {
            log.error("Error deleting note: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(createErrorResponse(e.getMessage()));
        }
    }
    
    /**
     * Search notes by title or category
     * GET /api/notes/search?keyword={keyword}
     */
    @GetMapping("/search")
    public ResponseEntity<List<Note>> searchNotes(@RequestParam String keyword) {
        log.info("REST: Searching notes with keyword: {}", keyword);
        List<Note> notes = noteService.searchNotes(keyword);
        return ResponseEntity.ok(notes);
    }
    
    /**
     * Get notes by category
     * GET /api/notes/category/{category}
     */
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Note>> getNotesByCategory(@PathVariable String category) {
        log.info("REST: Fetching notes for category: {}", category);
        List<Note> notes = noteService.getNotesByCategory(category);
        return ResponseEntity.ok(notes);
    }
    
    // Helper methods
    private Map<String, String> createErrorResponse(String message) {
        Map<String, String> response = new HashMap<>();
        response.put("error", message);
        return response;
    }
    
    private Map<String, String> createSuccessResponse(String message) {
        Map<String, String> response = new HashMap<>();
        response.put("message", message);
        return response;
    }
}

