package com.cwa.ticket.repository;

import com.cwa.ticket.domain.Ticket;
import com.cwa.ticket.dto.TicketSummaryDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    @Query("""
        SELECT t FROM Ticket t
        JOIN FETCH t.customer
        JOIN FETCH t.agent
    """)
    List<Ticket> findAllWithUsers();

    @Query("""
        SELECT new com.cwa.ticket.dto.TicketSummaryDto(
            t.id,
            t.title,
            t.description,
            t.status,
            t.priority,
            c.email,
            a.email
        ) FROM Ticket t
        JOIN t.customer c
        JOIN t.agent a
    """)
    List<TicketSummaryDto> findTicketSummaries();

    @Query("""
    SELECT t.status, COUNT(t)
            FROM Ticket t
            GROUP BY t.status
    """)
    List<Object[]> countTicketsByStatus();
}
