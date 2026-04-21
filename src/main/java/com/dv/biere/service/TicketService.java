package com.dv.biere.service;

import com.dv.biere.dto.TicketDto;
import com.dv.biere.entity.Ticket;
import com.dv.biere.entity.TicketId;
import com.dv.biere.mapper.TicketMapper;
import com.dv.biere.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;
    private final TicketMapper ticketMapper;

    // Constructeur
    public TicketService(TicketRepository ticketRepository, TicketMapper ticketMapper) {
        this.ticketRepository = ticketRepository;
        this.ticketMapper = ticketMapper;
    }

    // Méthode pour récupérer tous les tickets
    public List<TicketDto> getAllTickets() {
        return ticketRepository.findAll()  // Récupérer tous les tickets
                .stream()  // Flux de tickets
                .map(ticketMapper::toDto)  // Conversion de Ticket vers TicketDto
                .collect(Collectors.toList());  // Collecter sous forme de liste
    }

    // Méthode pour récupérer un ticket spécifique par son ID
    public TicketDto getTicketById(Integer annee, Integer numeroTicket) {
        TicketId ticketId = new TicketId(annee, numeroTicket);
        Optional<Ticket> ticket = ticketRepository.findById(ticketId);
        return ticket.map(ticketMapper::toDto).orElseThrow(() -> new RuntimeException("Ticket not found"));
    }
}
