package com.notes.secure_notes.services;

import com.notes.secure_notes.models.AuditLog;
import com.notes.secure_notes.models.Note;
import org.springframework.stereotype.Service;

import java.util.List;


public interface AuditLogService {
    void logNoteCreation(String username, Note note);

    void logNoteUpdate(String username,Note note);

    void logNoteDeletion(String username,Long noteId);

    List<AuditLog> getAllAuditLogs();

    List<AuditLog> getAllAuditLogsForNoteId(Long noteId);
}
