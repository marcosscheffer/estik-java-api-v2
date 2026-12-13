package com.marcos.estik.network.adapter.in.web.response;

import java.time.Instant;
import java.util.UUID;

public record NetworkDeviceSummaryResponse(
    UUID id,
    String name,
    Integer quantityPorts,
    String ip,
    String mac,
    NetworkFacilityResponse facility,
    Instant createdAt
) {
    
}
