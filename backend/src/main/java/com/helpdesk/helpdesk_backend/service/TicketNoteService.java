
package com.helpdesk.helpdesk_backend.service;

import com.helpdesk.helpdesk_backend.exception.TicketValidationException;
import com.helpdesk.helpdesk_backend.model.Ticket;
import com.helpdesk.helpdesk_backend.model.TicketNote;
import com.helpdesk.helpdesk_backend.model.User;
import com.helpdesk.helpdesk_backend.repository.TicketNoteRepository;
import com.helpdesk.helpdesk_backend.repository.TicketRepository;
import com.helpdesk.helpdesk_backend.repository.UserRepository;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TicketNoteService {

    private final TicketNoteRepository ticketNoteRepository;
    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;

    public TicketNoteService(
            TicketNoteRepository ticketNoteRepository,
            TicketRepository ticketRepository,
            UserRepository userRepository) {

        this.ticketNoteRepository = ticketNoteRepository;
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public List<TicketNote> getNotes(Long ticketId, String username) {

        Ticket ticket = getRequiredTicket(ticketId);
        User user = getRequiredUser(username);

        if ("IT_STAFF".equalsIgnoreCase(user.getRole())) {
            return ticketNoteRepository
                    .findByTicketIdOrderByCreatedAtAsc(ticketId);
        }

        if ("REQUESTER".equalsIgnoreCase(user.getRole())) {

            verifyTicketOwnership(ticket, user);

            return ticketNoteRepository
                    .findByTicketIdAndVisibleToRequesterTrueOrderByCreatedAtAsc(
                            ticketId);
        }

        throw new AccessDeniedException(
                "You do not have permission to view these notes.");
    }

    @Transactional
    public TicketNote addNote(
            Long ticketId,
            String content,
            boolean visibleToRequester,
            String username) {

        Ticket ticket = getRequiredTicket(ticketId);
        User user = getRequiredUser(username);

        if (content == null || content.trim().isEmpty()) {
            throw new TicketValidationException(
                    "Note content is required.");
        }

        if (content.trim().length() > 2000) {
            throw new TicketValidationException(
                    "Note cannot exceed 2000 characters.");
        }

        if ("IT_STAFF".equalsIgnoreCase(user.getRole())) {

            if (ticket.getAssignedStaff() == null
                    || !ticket.getAssignedStaff().getId().equals(user.getId())) {

                throw new AccessDeniedException(
                        "Only the assigned IT staff member can send a message on this ticket.");
            }

        } else if ("REQUESTER".equalsIgnoreCase(user.getRole())) {

            verifyTicketOwnership(ticket, user);

        } else {
            throw new AccessDeniedException(
                    "You do not have permission to add notes.");
        }

        TicketNote note = new TicketNote();
        note.setTicket(ticket);
        note.setAuthor(user);
        note.setContent(content.trim());

        note.setVisibleToRequester(
                "IT_STAFF".equalsIgnoreCase(user.getRole())
                        ? visibleToRequester
                        : true);

        return ticketNoteRepository.save(note);
    }

    private User getRequiredUser(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new TicketValidationException(
                        "Authenticated user was not found."));
    }

    private void verifyTicketOwnership(Ticket ticket, User user) {

        if (ticket.getRequester() == null
                || !ticket.getRequester().getId().equals(user.getId())) {

            throw new AccessDeniedException(
                    "You do not have permission to access this ticket.");
        }
    }

    private Ticket getRequiredTicket(Long ticketId) {

        if (ticketId == null) {
            throw new TicketValidationException(
                    "Ticket ID is required.");
        }

        return ticketRepository.findById(ticketId)
                .orElseThrow(() -> new TicketValidationException(
                        "Ticket #" + ticketId + " was not found."));
    }
}