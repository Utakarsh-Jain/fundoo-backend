
package com.fundoo.notes.service.impl;

import com.fundoo.notes.dto.request.NoteRequestDto;
import com.fundoo.notes.dto.response.NoteResponseDto;
import com.fundoo.notes.entity.Note;
import com.fundoo.notes.entity.User;
import com.fundoo.notes.exception.InvalidCredentialsException;
import com.fundoo.notes.exception.NoteNotFoundException;
import com.fundoo.notes.repository.NoteRepository;
import com.fundoo.notes.repository.ReminderRepository;
import com.fundoo.notes.repository.UserRepository;
import com.fundoo.notes.service.NoteService;
import com.fundoo.notes.service.TokenService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import com.fundoo.notes.dto.response.LabelResponseDto;

/*
 * Class Name  : NoteServiceImpl
 * Description : Implements note creation, retrieval and
 *               state update operations using JWT and caching.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */

@Service
public class NoteServiceImpl implements NoteService {

    private static final Logger logger =
            LoggerFactory.getLogger(NoteServiceImpl.class);

    private final NoteRepository noteRepository;
    private final UserRepository userRepository;
    private final TokenService tokenService;
    private final ReminderRepository reminderRepository;

    // Initializes NoteServiceImpl dependencies.
    public NoteServiceImpl(
            NoteRepository noteRepository,
            UserRepository userRepository,
            TokenService tokenService,
            ReminderRepository reminderRepository) {

        this.noteRepository = noteRepository;
        this.userRepository = userRepository;
        this.tokenService = tokenService;
        this.reminderRepository = reminderRepository;
    }

    // Handles create note.
    @Override
    @Transactional
    @CacheEvict(value = "notes", allEntries = true)
    public NoteResponseDto createNote(
            NoteRequestDto requestDto,
            String token) {

        logger.info("Note creation process started");

        User user = findUserFromToken(token);

        Note note = new Note();
        note.setTitle(requestDto.getTitle());
        note.setDescription(requestDto.getDescription());
        note.setUser(user);

        Note savedNote = noteRepository.save(note);

        logger.info(
                "Note created successfully. Note ID: {}, User ID: {}",
                savedNote.getId(),
                user.getId()
        );

        return mapToResponse(savedNote);
    }

    // Handles get all notes.
    @Override
    @Transactional(readOnly = true)
    @Cacheable(value = "notes", key = "#root.target.getUserIdFromToken(#p0)")
    public List<NoteResponseDto> getAllNotes(String token) {

        logger.info("Fetching notes for authenticated user");

        User user = findUserFromToken(token);

        List<Note> notes = noteRepository.findByUserId(user.getId());

        logger.debug(
                "Retrieved {} notes for User ID: {}",
                notes.size(),
                user.getId()
        );

        return notes.stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Handles update note.
    @Override
    @Transactional
    @CacheEvict(value = "notes", allEntries = true)
    public NoteResponseDto updateNote(
            Long noteId,
            NoteRequestDto requestDto,
            String token) {

        logger.info("Note update requested for Note ID: {}", noteId);

        Note note = findNoteForUser(noteId, token);
        note.setTitle(requestDto.getTitle());
        note.setDescription(requestDto.getDescription());

        Note updatedNote = noteRepository.save(note);

        logger.info("Note updated successfully. Note ID: {}", noteId);

        return mapToResponse(updatedNote);
    }

    // Handles restore note.
    @Override
    @Transactional
    @CacheEvict(value = "notes", allEntries = true)
    public NoteResponseDto restoreNote(Long noteId, String token) {

        logger.info("Note restore requested for Note ID: {}", noteId);

        Note note = findNoteForUser(noteId, token);
        note.setTrashed(false);

        Note restoredNote = noteRepository.save(note);

        logger.info("Note restored successfully. Note ID: {}", noteId);

        return mapToResponse(restoredNote);
    }

    // Handles permanently delete note.
    @Override
    @Transactional
    @CacheEvict(value = "notes", allEntries = true)
    public void permanentlyDeleteNote(Long noteId, String token) {

        logger.info("Permanent delete requested for Note ID: {}", noteId);

        Note note = findNoteForUser(noteId, token);

        reminderRepository.findByNoteIdAndUserId(
                        noteId,
                        note.getUser().getId())
                .ifPresent(reminderRepository::delete);

        noteRepository.delete(note);

        logger.info("Note permanently deleted. Note ID: {}", noteId);
    }

    // Handles toggle pin.
    @Override
    @Transactional
    @CacheEvict(value = "notes", allEntries = true)
    public NoteResponseDto togglePin(Long noteId, String token) {

        logger.info("Pin update requested for Note ID: {}", noteId);

        Note note = findNoteForUser(noteId, token);
        note.setPinned(!note.isPinned());

        Note updatedNote = noteRepository.save(note);

        logger.info("Pin state updated for Note ID: {}", noteId);

        return mapToResponse(updatedNote);
    }

    // Handles toggle archive.
    @Override
    @Transactional
    @CacheEvict(value = "notes", allEntries = true)
    public NoteResponseDto toggleArchive(Long noteId, String token) {

        logger.info("Archive update requested for Note ID: {}", noteId);

        Note note = findNoteForUser(noteId, token);
        note.setArchived(!note.isArchived());

        Note updatedNote = noteRepository.save(note);

        logger.info("Archive state updated for Note ID: {}", noteId);

        return mapToResponse(updatedNote);
    }

    // Handles toggle trash.
    @Override
    @Transactional
    @CacheEvict(value = "notes", allEntries = true)
    public NoteResponseDto toggleTrash(Long noteId, String token) {

        logger.info("Trash update requested for Note ID: {}", noteId);

        Note note = findNoteForUser(noteId, token);
        note.setTrashed(!note.isTrashed());

        Note updatedNote = noteRepository.save(note);

        logger.info("Trash state updated for Note ID: {}", noteId);

        return mapToResponse(updatedNote);
    }

    /*
     * Returns authenticated user's ID for the cache key.
     */
    public Long getUserIdFromToken(String token) {
        return findUserFromToken(token).getId();
    }

    // Handles find note for user.
    private Note findNoteForUser(Long noteId, String token) {

        User user = findUserFromToken(token);

        Note note = noteRepository.findById(noteId)
                .orElseThrow(() -> {
                    logger.warn("Note not found. Note ID: {}", noteId);
                    return new NoteNotFoundException("Note not found");
                });

        if (!note.getUser().getId().equals(user.getId())) {

            logger.warn(
                    "Unauthorized note modification attempt. Note ID: {}, User ID: {}",
                    noteId,
                    user.getId()
            );

            throw new NoteNotFoundException("Note not found");
        }

        return note;
    }

    // Handles find user from token.
    private User findUserFromToken(String token) {

        if (token == null || token.isBlank()) {

            logger.warn("Authorization token is missing");

            throw new InvalidCredentialsException(
                    "Authorization token is required");
        }

        String jwt = token.startsWith("Bearer ")
                ? token.substring(7).trim()
                : token.trim();

        if (!tokenService.isTokenValid(jwt)) {

            logger.warn("Invalid or expired JWT");

            throw new InvalidCredentialsException(
                    "Invalid or expired token");
        }

        String email = tokenService.extractSubject(jwt);

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new InvalidCredentialsException(
                        "User associated with token not found"));

        logger.debug(
                "JWT authentication successful for User ID: {}",
                user.getId()
        );

        return user;
    }

    // Handles map to response.
    private NoteResponseDto mapToResponse(Note note) {

        List<LabelResponseDto> labels = note.getLabels()
                .stream()
                .map(label -> new LabelResponseDto(
                        label.getId(),
                        label.getName()
                ))
                .toList();

        return new NoteResponseDto(
                note.getId(),
                note.getTitle(),
                note.getDescription(),
                note.isPinned(),
                note.isArchived(),
                note.isTrashed(),
                labels
        );
    }

}

