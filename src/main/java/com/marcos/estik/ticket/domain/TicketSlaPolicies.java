package com.marcos.estik.ticket.domain;

import java.time.Duration;
import java.time.Instant;
import java.util.UUID;

import com.marcos.estik.ticket.domain.enums.PriorityEnum;
import com.marcos.estik.ticket.domain.enums.SlaPoliciesEnum;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter 
@AllArgsConstructor 
public class TicketSlaPolicies {
    private UUID id;
    private UUID ticketId;
    private Instant slaStartAt;
    private Instant slaWarnAt;
    private Instant dueAt;
    private Instant resolvedAt;
    private Instant cancelledAt;

    public static TicketSlaPolicies created(UUID ticketId, PriorityEnum priority) {
        Instant slaStartAt = Instant.now();
        Instant dueAt = Instant.now();
        Instant slaWarnAt = Instant.now();

        switch (priority.name()) {
            case "MILD":
                dueAt = dueAt.plus(Duration.ofDays(15));
                slaWarnAt = slaWarnAt.plus(Duration.ofDays(12));
                break;
            case "MODERATE":
                dueAt = dueAt.plus(Duration.ofDays(10));
                slaWarnAt = slaWarnAt.plus(Duration.ofDays(8));
                break;
            case "URGENT":
                dueAt = dueAt.plus(Duration.ofDays(5));
                slaWarnAt = slaWarnAt.plus(Duration.ofDays(4));;
                break;
            default:
                break;
        }
        
        return new TicketSlaPolicies(
            UUID.randomUUID(),
            ticketId,
            slaStartAt, 
            slaWarnAt, 
            dueAt,
            null,
            null
        );
    }

    public void resolve() {
        this.resolvedAt = Instant.now();
    }

    public void reopen(PriorityEnum priority) {
        this.resolvedAt = null;
        this.cancelledAt = null;
        this.slaStartAt = Instant.now();

        switch (priority.name()) {
            case "MILD":
                this.dueAt = this.slaStartAt.plus(Duration.ofDays(15));
                this.slaWarnAt = this.slaStartAt.plus(Duration.ofDays(12));
                break;
            case "MODERATE":
                this.dueAt = this.slaStartAt.plus(Duration.ofDays(10));
                this.slaWarnAt = this.slaStartAt.plus(Duration.ofDays(8));
                break;
            case "URGENT":
                this.dueAt = this.slaStartAt.plus(Duration.ofDays(5));
                this.slaWarnAt = this.slaStartAt.plus(Duration.ofDays(4));;
                break;
            default:
                break;
        }
    }

    public void cancel() {
        this.cancelledAt = Instant.now();
    }

    public SlaPoliciesEnum getPolicies() {
        Instant now = Instant.now();
        
        if (cancelledAt != null) {
            return SlaPoliciesEnum.NONE;
        }

        if (resolvedAt != null) {
            return this.resolvedAt.isAfter(this.dueAt)
                ? SlaPoliciesEnum.BREACHED
                : SlaPoliciesEnum.MET;
        }

        if (!now.isBefore(this.dueAt)) {
            return SlaPoliciesEnum.OVERDUE;
        }

        if (!now.isBefore(this.slaWarnAt)) {
            return SlaPoliciesEnum.AT_RISK;
        }
       
        return SlaPoliciesEnum.ON_TIME;
    }
}
