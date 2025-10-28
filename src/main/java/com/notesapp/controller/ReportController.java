package com.notesapp.controller;

import com.notesapp.model.Note;
import com.notesapp.service.NoteService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "*")
public class ReportController {
    
    private final NoteService noteService;
    
    /**
     * Get recently created notes
     * GET /api/reports/recent-notes
     */
    @GetMapping("/recent-notes")
    public ResponseEntity<List<Note>> getRecentNotes() {
        log.info("REST: Fetching recent notes");
        List<Note> notes = noteService.getRecentNotes();
        return ResponseEntity.ok(notes);
    }
    
    /**
     * Get notes created after a specific date
     * GET /api/reports/notes-after?days={days}
     */
    @GetMapping("/notes-after")
    public ResponseEntity<List<Note>> getNotesAfterDays(@RequestParam(defaultValue = "7") int days) {
        log.info("REST: Fetching notes created in last {} days", days);
        LocalDateTime date = LocalDateTime.now().minusDays(days);
        List<Note> notes = noteService.getNotesAfterDate(date);
        return ResponseEntity.ok(notes);
    }
}

