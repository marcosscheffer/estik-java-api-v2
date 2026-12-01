package com.marcos.estik.ticket.application.ports.out;

import java.util.UUID;

import com.marcos.estik.ticket.domain.TicketSlaPolicies;

public interface TicketSlaPoliciesRepositoryPort {
    
    TicketSlaPolicies save(TicketSlaPolicies ticketSlaPolicies);

    TicketSlaPolicies findByTicketId(UUID ticketId);

    Boolean existsByTicketId(UUID ticketId);

    void deleteByTicketId(UUID ticketId);

}
