package com.cwa.ticket.service;

import com.cwa.ticket.domain.Ticket;
import com.cwa.ticket.dto.TicketSummaryDto;
import com.cwa.ticket.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository ticketRepository;
    private final EmailService emailService;

    public List<Ticket> getAllTickets() {
        return ticketRepository.findAllWithUsers();
    }

    public List<TicketSummaryDto> getTicketSummaries() {
        return ticketRepository.findTicketSummaries();
    }

    public Ticket createTicket(Ticket ticket) {
        log.info("Creating ticket on thread {}", Thread.currentThread().getName());
        var savedTicket = ticketRepository.save(ticket);
        emailService.sendTicketCreationEmail(savedTicket);

        return savedTicket;
    }
}
