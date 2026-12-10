package com.marcos.estik.network.adapter.in.web.response;

import java.util.UUID;

public record NetworkComputerResponse(
    UUID id,
    String name
) {
    
}
