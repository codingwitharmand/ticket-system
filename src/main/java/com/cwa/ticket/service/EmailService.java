package com.cwa.ticket.service;

import com.cwa.ticket.domain.Ticket;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class EmailService {

    @Async("taskExecutor")
    public void sendTicketCreationEmail(Ticket ticket) {
        log.info("Sending email about ticket {} on thread {}", ticket.getId(), Thread.currentThread().getName());
        try {
            Thread.sleep(3000);
            log.info("Email sent about ticket {}", ticket.getId());
        } catch (InterruptedException e) {
            log.error("Error sending email about ticket {}", ticket.getId(), e);
        }
    }
}
