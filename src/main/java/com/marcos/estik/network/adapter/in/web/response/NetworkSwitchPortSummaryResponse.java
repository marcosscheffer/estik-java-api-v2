package com.marcos.estik.network.adapter.in.web.response;

import java.util.UUID;

public record NetworkSwitchPortSummaryResponse(
    UUID id,
    Integer port,
    NetworkSwitchSummaryResponse networkSwitch
) {
    
}
