package com.marcos.estik.network.application.ports.out;

import java.util.UUID;

import com.marcos.estik.network.application.view.NetworkFacilityInfo;

public interface LoadNetworkFindFacilityByidPort {
    
    NetworkFacilityInfo execute(UUID id);

}
