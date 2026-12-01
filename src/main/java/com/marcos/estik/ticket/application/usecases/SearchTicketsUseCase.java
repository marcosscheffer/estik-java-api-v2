package com.marcos.estik.ticket.application.usecases;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.marcos.estik.security.AuthenticatedUser;
import com.marcos.estik.shared.application.pagination.PageResult;
import com.marcos.estik.shared.domain.user.PermissionEnum;
import com.marcos.estik.ticket.application.command.SearchTicketsCommand;
import com.marcos.estik.ticket.application.command.SearchTicketsFilter;
import com.marcos.estik.ticket.application.ports.in.SearchTicketsPort;
import com.marcos.estik.ticket.application.ports.out.AssigneedRepositoryPort;
import com.marcos.estik.ticket.application.ports.out.ForwardedRepositoryPort;
import com.marcos.estik.ticket.application.ports.out.LoadTicketFindFacilityByIdPort;
import com.marcos.estik.ticket.application.ports.out.LoadTicketFindSpecializationByIdPort;
import com.marcos.estik.ticket.application.ports.out.LoadTicketFindUserByIdPort;
import com.marcos.estik.ticket.application.ports.out.TicketRepositoryPort;
import com.marcos.estik.ticket.application.ports.out.TicketSlaPoliciesRepositoryPort;
import com.marcos.estik.ticket.application.view.TicketAssigneedInfo;
import com.marcos.estik.ticket.application.view.TicketForwardedInfo;
import com.marcos.estik.ticket.application.view.TicketSlaPoliciesInfo;
import com.marcos.estik.ticket.application.view.TicketView;
import com.marcos.estik.ticket.domain.Ticket;
import com.marcos.estik.ticket.domain.TicketSlaPolicies;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class SearchTicketsUseCase implements SearchTicketsPort {

    private final TicketRepositoryPort ticketRepositoryPort;
    private final TicketSlaPoliciesRepositoryPort ticketSlaPoliciesRepositoryPort;
    private final LoadTicketFindFacilityByIdPort loadTicketFindFacilityByIdPort;
    private final AssigneedRepositoryPort assigneedRepositoryPort;
    private final ForwardedRepositoryPort forwardedRepositoryPort;
    private final LoadTicketFindUserByIdPort loadTicketFindUserByIdPort;
    private final LoadTicketFindSpecializationByIdPort loadTicketFindSpecializationByIdPort;

    @Override
    @Transactional(readOnly = true)
    public PageResult<TicketView> execute(SearchTicketsCommand command, AuthenticatedUser principal) {
        PageResult<Ticket> tickets = ticketRepositoryPort.searchTickets(
            new SearchTicketsFilter(
                command.title(),
                command.status(),
                command.priority(),
                command.specializationId(),
                command.facilityId(),
                command.requesterId(),
                command.regulatorId(),
                command.forwardedId(),
                command.assigneeId(),
                visibleUserId(principal),
                visibleSpecializationId(principal),
                command.page()
            )
        );

        return tickets.map(ticket -> new TicketView(
                ticket,
                loadTicketFindUserByIdPort.execute(ticket.getRequesterId()),
                ticket.getRegulatorId() == null ? null : loadTicketFindUserByIdPort.execute(ticket.getRegulatorId()),
                loadTicketFindFacilityByIdPort.execute(ticket.getFacilityId()),
                ticket.getSpecializationId() == null ? null : loadTicketFindSpecializationByIdPort.execute(ticket.getSpecializationId()),
                getForwardedInfo(ticket),
                getAssigneedInfo(ticket),
                getSlaPoliciesInfo(ticket)
            )
        );
    }

    private List<TicketForwardedInfo> getForwardedInfo(Ticket ticket) {
        return forwardedRepositoryPort.searchForwarded(ticket.getId())
            .stream()
            .map(
                userForwarded -> new TicketForwardedInfo(
                    userForwarded.getId(),
                    loadTicketFindUserByIdPort.execute(userForwarded.getUserId())
                )
            ).toList();
    }
    private List<TicketAssigneedInfo> getAssigneedInfo(Ticket ticket) {
        return assigneedRepositoryPort.searchAssigneed(ticket.getId())
            .stream()
            .map(
                assigneeUser -> new TicketAssigneedInfo(
                    assigneeUser.getId(),
                    loadTicketFindUserByIdPort.execute(assigneeUser.getUserId())
                )
            ).toList();
    }

    private TicketSlaPoliciesInfo getSlaPoliciesInfo(Ticket ticket) {
        TicketSlaPolicies slaPolicies = ticketSlaPoliciesRepositoryPort.findByTicketId(ticket.getId());
        if (slaPolicies == null) return null;

        return new TicketSlaPoliciesInfo(
            slaPolicies.getId(),
            slaPolicies.getSlaStartAt(),
            slaPolicies.getSlaWarnAt(),
            slaPolicies.getDueAt(),
            slaPolicies.getResolvedAt(),
            slaPolicies.getCancelledAt(),
            slaPolicies.getPolicies()
        );
    }

    private UUID visibleUserId(AuthenticatedUser principal) {
        if (principal.has(PermissionEnum.TICKET_MANAGE)) {
            return null;
        }

        return principal.id();
    } 

    private UUID visibleSpecializationId(AuthenticatedUser principal) {
        if (principal.has(PermissionEnum.TICKET_MANAGE)) {
            return null;
        }

        if(principal.has(PermissionEnum.TICKET_SUPERVISOR)) {
            return principal.specializationId();
        }

        return null;
    }
}
