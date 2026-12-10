package com.marcos.estik.network.adapter.in.web.response;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record NetworkSwitchResponse(
    UUID id,
    String name,
    Integer quantityPorts,
    NetworkFacilityResponse facility,
    Instant createdAt,
    List<NetworkSwitchPortResponse> ports
) {
    
}
