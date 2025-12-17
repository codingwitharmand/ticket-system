package com.cwa.ticket.service;

import com.cwa.ticket.domain.Ticket;
import com.cwa.ticket.dto.TicketSummaryDto;
import com.cwa.ticket.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository ticketRepository;

    public List<Ticket> getAllTickets() {
        return ticketRepository.findAllWithUsers();
    }

    public List<TicketSummaryDto> getTicketSummaries() {
        return ticketRepository.findTicketSummaries();
    }

    public Ticket createTicket(Ticket ticket) {
        return ticketRepository.save(ticket);
    }
}
