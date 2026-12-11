package com.marcos.estik.network.adapter.in.web.response;

import java.util.UUID;

public record NetworkDevicePortResponse(
    UUID id,
    Integer port,
    NetworkInterfaceSummaryResponse networkInterface
) {
    
}
