package com.marcos.estik.network.application.view;

import java.time.Instant;
import java.util.UUID;

public record NetworkInterfaceView(
    UUID id,
    NetworkComputerInfo computer,
    NetworkDeviceInfo linkedDevice,
    NetworkDevicePortInfo linkedDevicePort,
    NetworkDevicePortInfo networkDevicePort,
    String equipament,
    String ramal,
    String mac,
    String ip,
    String point,
    Instant createdAt
) {

}