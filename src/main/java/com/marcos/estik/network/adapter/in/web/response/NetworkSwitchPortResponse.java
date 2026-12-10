package com.marcos.estik.network.adapter.in.web.response;

import java.util.UUID;

public record NetworkSwitchPortResponse(
    UUID id,
    Integer port,
    NetworkInterfaceSummaryResponse networkInterface
) {
    
}
