package com.marcos.estik.network.application.command;

import java.util.UUID;

import com.marcos.estik.network.domain.NetworkConnectionEnum;

public record CreateInterfaceCommand(
    UUID computerId,
    UUID networkSwitchPortId,
    String equipament,
    NetworkConnectionEnum connection,
    String ramal,
    String mac,
    String point,
    String ip
) {
    
}
