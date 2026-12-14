package com.marcos.estik.network.application.command;

import java.util.UUID;

public record CreateInterfaceCommand(
    UUID computerId,
    UUID networkDevicePortId,
    UUID linkedDeviceId,
    UUID linkedDevicePortId,
    String equipament,
    String ramal,
    String mac,
    String point,
    String ip
) {
    
}
