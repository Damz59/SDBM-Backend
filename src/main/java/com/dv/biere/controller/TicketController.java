package com.dv.biere.controller;

import com.dv.biere.dto.TicketDto;
import com.dv.biere.service.TicketService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/ticket")
public class TicketController {

    private final TicketService ticketService;

    // Constructeur pour l'injection du service
    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    // Endpoint pour récupérer tous les tickets
    @GetMapping
    public List<TicketDto> getAllTickets() {
        return ticketService.getAllTickets();
    }

    // Endpoint pour récupérer un ticket spécifique par son ID
    @GetMapping("/{annee}/{numeroTicket}")
    public TicketDto getTicketById(@PathVariable Integer annee, @PathVariable Integer numeroTicket) {
        return ticketService.getTicketById(annee, numeroTicket);
    }
}
