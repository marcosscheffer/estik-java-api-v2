package com.marcos.estik.network.adapter.in.web.response;

import java.util.UUID;

public record NetworkInterfaceSummaryResponse(
    UUID id,
    String equipament,
    NetworkSwitchSummaryResponse networkSwitch
) {
    
}
