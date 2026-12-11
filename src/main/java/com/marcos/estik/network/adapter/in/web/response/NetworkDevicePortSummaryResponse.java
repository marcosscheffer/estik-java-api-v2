package com.marcos.estik.network.adapter.in.web.response;

import java.util.UUID;

public record NetworkDevicePortSummaryResponse(
    UUID id,
    Integer port,
    NetworkDeviceSummaryResponse networkDevice
) {
    
}
