package com.cwa.ticket;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TicketApplication {

    static void main(String[] args) {
        SpringApplication.run(TicketApplication.class, args);
    }

    private TicketApplication() {}

}
