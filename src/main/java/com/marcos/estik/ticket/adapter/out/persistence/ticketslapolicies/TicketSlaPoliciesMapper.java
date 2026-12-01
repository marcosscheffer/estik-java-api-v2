package com.marcos.estik.ticket.adapter.out.persistence.ticketslapolicies;

import org.mapstruct.Mapper;

import com.marcos.estik.ticket.domain.TicketSlaPolicies;

@Mapper(componentModel = "spring")
public interface TicketSlaPoliciesMapper {

    TicketSlaPoliciesEntity toEntity(TicketSlaPolicies ticketSlaPolicies);

    TicketSlaPolicies toDomain(TicketSlaPoliciesEntity ticketSlaPolicies);
    
}
