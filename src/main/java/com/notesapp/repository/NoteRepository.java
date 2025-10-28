package com.notesapp.repository;

import com.notesapp.model.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {
    
    /**
     * Find all notes by user ID
     * @param userId User ID
     * @return List of notes
     */
    List<Note> findByUserUserId(Long userId);
    
    /**
     * Find notes by category
     * @param category Category name
     * @return List of notes
     */
    List<Note> findByCategory(String category);
    
    /**
     * Find notes by user ID and category
     * @param userId User ID
     * @param category Category name
     * @return List of notes
     */
    List<Note> findByUserUserIdAndCategory(Long userId, String category);
    
    /**
     * Search notes by title containing keyword
     * @param keyword Search keyword
     * @return List of notes
     */
    List<Note> findByTitleContainingIgnoreCase(String keyword);
    
    /**
     * Search notes by title or category
     * @param title Title keyword
     * @param category Category keyword
     * @return List of notes
     */
    @Query("SELECT n FROM Note n WHERE LOWER(n.title) LIKE LOWER(CONCAT('%', :title, '%')) " +
           "OR LOWER(n.category) LIKE LOWER(CONCAT('%', :category, '%'))")
    List<Note> searchByTitleOrCategory(@Param("title") String title, @Param("category") String category);
    
    /**
     * Find notes created after a specific date
     * @param date Date threshold
     * @return List of notes
     */
    List<Note> findByCreatedAtAfter(LocalDateTime date);
    
    /**
     * Find recent notes (last 10)
     * @return List of recent notes
     */
    @Query("SELECT n FROM Note n ORDER BY n.createdAt DESC")
    List<Note> findRecentNotes();
    
    /**
     * Find notes by user ID ordered by creation date descending
     * @param userId User ID
     * @return List of notes
     */
    List<Note> findByUserUserIdOrderByCreatedAtDesc(Long userId);
}

