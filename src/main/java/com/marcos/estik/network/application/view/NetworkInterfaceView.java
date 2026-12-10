package com.marcos.estik.network.application.view;

import java.time.Instant;
import java.util.UUID;

import com.marcos.estik.network.domain.NetworkConnectionEnum;

public record NetworkInterfaceView(
    UUID id,
    NetworkComputerInfo computer,
    String equipament,
    NetworkConnectionEnum connection,
    String ramal,
    String mac,
    String ip,
    Instant createdAt,
    Instant updatedAt 
) {

}