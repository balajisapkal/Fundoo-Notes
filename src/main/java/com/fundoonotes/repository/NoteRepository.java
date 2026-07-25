package com.fundoonotes.repository;

import com.fundoonotes.entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for Note entity persistence operations.
 */
@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {

    /**
     * Find all notes belonging to a specific user.
     */
    List<Note> findByUserId(Long userId);

    /**
     * Find active notes (not archived and not trashed) for a user.
     */
    List<Note> findByUserIdAndArchivedFalseAndTrashedFalse(Long userId);

    /**
     * Search notes by title (case-insensitive) for a specific user.
     */
    List<Note> findByUserIdAndTitleContainingIgnoreCase(Long userId, String title);
}
