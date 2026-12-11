package com.marcos.estik.network.adapter.in.web.request;

import java.util.UUID;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateDeviceRequest(
    @NotBlank
    String name,
    @NotNull
    @Positive
    Integer quantityPorts,
    @NotNull
    UUID facilityId
) {
    
}
