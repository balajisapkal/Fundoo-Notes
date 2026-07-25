package com.fundoonotes.service;

import com.fundoonotes.dto.request.NoteRequestDto;
import com.fundoonotes.dto.response.NoteResponseDto;

import java.util.List;

/**
 * Service interface for note-related operations.
 */
public interface NoteService {

    NoteResponseDto createNote(NoteRequestDto dto, String token);

    List<NoteResponseDto> getAllNotes(String token);

    NoteResponseDto pinNote(Long noteId, String token);

    NoteResponseDto unpinNote(Long noteId, String token);

    NoteResponseDto archiveNote(Long noteId, String token);

    NoteResponseDto unarchiveNote(Long noteId, String token);

    NoteResponseDto trashNote(Long noteId, String token);

    NoteResponseDto restoreNote(Long noteId, String token);
}
