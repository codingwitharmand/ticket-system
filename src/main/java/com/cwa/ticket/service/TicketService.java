package com.cwa.ticket.service;

import com.cwa.ticket.domain.Ticket;
import com.cwa.ticket.dto.TicketSummaryDto;
import com.cwa.ticket.repository.TicketRepository;
import io.micrometer.core.annotation.Timed;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository ticketRepository;
    private final EmailService emailService;

    public List<Ticket> getAllTickets() {
        log.info("Getting all tickets");
        return ticketRepository.findAllWithUsers();
    }

    public List<TicketSummaryDto> getTicketSummaries() {
        log.info("Getting ticket summaries");
        return ticketRepository.findTicketSummaries();
    }

    @Timed(value = "ticket.creation.time", description = "Time taken to create a ticket")
    @CacheEvict(value = "ticket-count-by-status", key = "'getTicketCountByStatus'" )
    public Ticket createTicket(Ticket ticket) {
        log.info("Creating ticket on thread {}", Thread.currentThread().getName());
        var savedTicket = ticketRepository.save(ticket);
        emailService.sendTicketCreationEmail(savedTicket);

        return savedTicket;
    }

    //@Cacheable(value = "ticket", key = "#root.methodName")
    public Map<String, Long> getTicketCountByStatus() {
        var result = ticketRepository.countTicketsByStatus();
        return result.stream()
                .collect(Collectors.toMap(
                        entry -> ((Ticket.Status) entry[0]).name(),
                        entry -> (Long) entry[1]
                ));
    }
}
