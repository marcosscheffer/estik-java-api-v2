package com.marcos.estik.network.application.command;

import java.util.UUID;

public record CreateSwitchCommand(
    String name,
    Integer quantityPorts,
    UUID facilityId
) {
    
}
