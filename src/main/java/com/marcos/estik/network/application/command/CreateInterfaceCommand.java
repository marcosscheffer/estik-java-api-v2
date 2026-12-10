package com.marcos.estik.network.application.command;

import java.util.UUID;

public record CreateInterfaceCommand(
    UUID computerId,
    UUID networkSwitchPortId,
    String equipament,
    String ramal,
    String mac,
    String point,
    String ip
) {
    
}
