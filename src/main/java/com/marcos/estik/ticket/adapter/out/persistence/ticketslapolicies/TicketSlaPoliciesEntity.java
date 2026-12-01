package com.marcos.estik.ticket.adapter.out.persistence.ticketslapolicies;

import java.time.Instant;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "ticket_sla_policies")
@Getter
@Setter
public class TicketSlaPoliciesEntity {
    @Id
    private UUID id;

    @Column(name = "ticket_id")
    private UUID ticketId;

    @Column(name = "sla_start_at")
    private Instant slaStartAt;

    @Column(name = "sla_warn_at")
    private Instant slaWarnAt;

    @Column(name = "due_at")
    private Instant dueAt;

    @Column(name = "resolved_at")
    private Instant resolvedAt;

    @Column(name = "cancelled_at")
    private Instant cancelledAt;
}
