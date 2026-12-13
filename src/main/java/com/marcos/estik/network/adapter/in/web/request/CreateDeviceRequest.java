package com.marcos.estik.network.adapter.in.web.request;

import java.util.UUID;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

public record CreateDeviceRequest(
    @NotBlank
    String name,
    @NotNull
    @Positive
    Integer quantityPorts,
    @Pattern(
        regexp = "^((25[0-5]|2[0-4][0-9]|1[0-9][0-9]|[1-9]?[0-9])\\.){3}(25[0-5]|2[0-4][0-9]|1[0-9][0-9]|[1-9]?[0-9])$",
        message = "Ip address invalid"
    )
    String ip,
    @Pattern(
        regexp = "^([0-9A-Fa-f]{2}[:-]){5}[0-9A-Fa-f]{2}$",
        message = "MAC invalid"
    )
    String mac,
    @NotNull
    UUID facilityId
) {
    
}
