package com.marcos.estik.ticket.application.usecases;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.marcos.estik.security.AuthenticatedUser;
import com.marcos.estik.ticket.application.command.UpdateTicketCommand;
import com.marcos.estik.ticket.application.ports.in.UpdateTicketPort;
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
public class UpdateTicketUseCase implements UpdateTicketPort {

    private final TicketRepositoryPort ticketRepositoryPort;
    private final TicketSlaPoliciesRepositoryPort ticketSlaPoliciesRepositoryPort;
    private final ForwardedRepositoryPort forwardedRepositoryPort;
    private final AssigneedRepositoryPort assigneedRepositoryPort;
    private final LoadTicketFindFacilityByIdPort loadTicketFindFacilityByIdPort;
    private final LoadTicketFindUserByIdPort loadTicketFindUserByIdPort;
    private final LoadTicketFindSpecializationByIdPort loadTicketFindSpecializationByIdPort;
    
    @Override
    public TicketView execute(UpdateTicketCommand command, UUID ticketId, AuthenticatedUser principal) {
        Ticket ticket = ticketRepositoryPort.findTicketById(ticketId);


        ticket.updateDetails(
            principal.id(),
            command.title(),
            command.description(), 
            command.specializationId()
        );

        ticketRepositoryPort.save(ticket);
        return new TicketView(
            ticket,
            loadTicketFindUserByIdPort.execute(ticket.getRequesterId()),
            ticket.getRegulatorId() == null ? null : loadTicketFindUserByIdPort.execute(ticket.getRegulatorId()),
            loadTicketFindFacilityByIdPort.execute(ticket.getFacilityId()),
            ticket.getSpecializationId() == null ? null : loadTicketFindSpecializationByIdPort.execute(ticket.getSpecializationId()),
            getTicketForwardedInfos(ticket),
            getTicketAssigneedInfo(ticket),
            getSlaPoliciesInfo(ticket)
        );
    }

    private List<TicketAssigneedInfo> getTicketAssigneedInfo(Ticket ticket) {
        return assigneedRepositoryPort.searchAssigneed(ticket.getId())
            .stream()
            .map(
                assigneeUser -> new TicketAssigneedInfo(
                    assigneeUser.getId(),
                    loadTicketFindUserByIdPort.execute(assigneeUser.getUserId())
                )
            ).toList();
    }

    private List<TicketForwardedInfo> getTicketForwardedInfos(Ticket ticket) {
        return forwardedRepositoryPort.searchForwarded(ticket.getId()).stream()
            .map(
                userForwarded -> new TicketForwardedInfo(
                    userForwarded.getId(),
                    loadTicketFindUserByIdPort.execute(userForwarded.getUserId())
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
}
