package com.k05es.ticketservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/** Точка входа REST-приложения ticket-service. */
@SpringBootApplication
@EnableScheduling
public class TicketServiceApplication {

/** Выполняет функциональность операции main. */
    public static void main(String[] args) {
        SpringApplication.run(TicketServiceApplication.class, args);
    }
}