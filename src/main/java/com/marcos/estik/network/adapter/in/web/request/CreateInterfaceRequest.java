package com.marcos.estik.network.adapter.in.web.request;

import java.util.UUID;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record CreateInterfaceRequest(
    
    UUID computerId,
    
    @NotNull
    UUID networkDevicePortId,
    UUID linkedDeviceId,
    UUID linkedDevicePortId,
    String equipament,
    String ramal,

    @Pattern(
        regexp = "^([0-9A-Fa-f]{2}[:-]){5}[0-9A-Fa-f]{2}$",
        message = "MAC invalid"
    )
    String mac,
    String point,

    @Pattern(
        regexp = "^((25[0-5]|2[0-4][0-9]|1[0-9][0-9]|[1-9]?[0-9])\\.){3}(25[0-5]|2[0-4][0-9]|1[0-9][0-9]|[1-9]?[0-9])$",
        message = "Ip address invalid"
    )
    String ip
) {
    
}
