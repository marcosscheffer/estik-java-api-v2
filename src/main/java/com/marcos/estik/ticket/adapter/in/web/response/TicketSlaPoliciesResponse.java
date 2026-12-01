package com.marcos.estik.ticket.adapter.in.web.response;

import java.time.Instant;
import java.util.UUID;

import com.marcos.estik.ticket.domain.enums.SlaPoliciesEnum;

public record TicketSlaPoliciesResponse(
    UUID id,
    Instant slaStartAt,
    Instant slaWarnAt,
    Instant dueAt,
    Instant resolvedAt,
    Instant cancelledAt,
    SlaPoliciesEnum slaPolicy
) {
    
}
