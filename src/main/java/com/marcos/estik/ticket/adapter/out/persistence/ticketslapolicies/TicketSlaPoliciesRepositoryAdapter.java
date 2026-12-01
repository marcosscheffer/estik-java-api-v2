package com.marcos.estik.ticket.adapter.out.persistence.ticketslapolicies;

import java.util.UUID;

import org.springframework.stereotype.Component;

import com.marcos.estik.ticket.application.ports.out.TicketSlaPoliciesRepositoryPort;
import com.marcos.estik.ticket.domain.TicketSlaPolicies;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class TicketSlaPoliciesRepositoryAdapter implements TicketSlaPoliciesRepositoryPort {

    private final TicketSlaPoliciesMapper ticketSlaPoliciesMapper;
    private final JpaTicketSlaPoliciesRepository jpaTicketSlaPoliciesRepository;
    
    @Override
    public TicketSlaPolicies save(TicketSlaPolicies ticketSlaPolicies) {
        TicketSlaPoliciesEntity entity = ticketSlaPoliciesMapper.toEntity(ticketSlaPolicies);
        TicketSlaPoliciesEntity savedEntity = jpaTicketSlaPoliciesRepository.save(entity);
        return ticketSlaPoliciesMapper.toDomain(savedEntity);
    }

    @Override
    public TicketSlaPolicies findByTicketId(UUID ticketId) {
        TicketSlaPoliciesEntity entity = jpaTicketSlaPoliciesRepository.findByTicketId(ticketId).orElse(null);
        return ticketSlaPoliciesMapper.toDomain(entity);
    }

    @Override
    public Boolean existsByTicketId(UUID ticketId) {
        return jpaTicketSlaPoliciesRepository.existsByTicketId(ticketId);
    }

    @Override
    public void deleteByTicketId(UUID ticketId) {
        jpaTicketSlaPoliciesRepository.deleteByTicketId(ticketId);
    }
}
