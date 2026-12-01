package com.marcos.estik.ticket.adapter.out.persistence.ticketslapolicies;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaTicketSlaPoliciesRepository extends JpaRepository<TicketSlaPoliciesEntity, UUID> {
    
    Optional<TicketSlaPoliciesEntity> findByTicketId(UUID ticketId);

    Boolean existsByTicketId(UUID ticketId);

    void deleteByTicketId(UUID ticketId);
}
