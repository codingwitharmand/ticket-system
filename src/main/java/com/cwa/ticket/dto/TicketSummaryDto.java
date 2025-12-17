package com.cwa.ticket.dto;

import com.cwa.ticket.domain.Ticket;

public record TicketSummaryDto(
        Long id,
        String title,
        String description,
        Ticket.Status status,
        Ticket.Priority priority,
        String customerEmail,
        String agentEmail
) {
}
