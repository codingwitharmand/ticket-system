package com.cwa.ticket.controller;

import com.cwa.ticket.domain.Ticket;
import com.cwa.ticket.dto.TicketSummaryDto;
import com.cwa.ticket.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/tickets")
public class TicketController {

    private final TicketRepository ticketRepository;

    @GetMapping
    public ResponseEntity<List<Ticket>> getAllTickets() {
        return ResponseEntity.ok(ticketRepository.findAllWithUsers());
    }

    @GetMapping("/summary")
    public ResponseEntity<List<TicketSummaryDto>> getTicketSummaries() {
        return ResponseEntity.ok(ticketRepository.findTicketSummaries());
    }
}
