package com.marcos.estik.network.adapter.out.facility;

import java.util.UUID;

import org.springframework.stereotype.Component;

import com.marcos.estik.facility.application.ports.in.FindFacilityByIdPort;
import com.marcos.estik.network.application.ports.out.LoadNetworkFindFacilityByidPort;
import com.marcos.estik.network.application.view.NetworkFacilityInfo;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class LoadNetworkFindFacilityByIdAdapter implements LoadNetworkFindFacilityByidPort {
    
    private final FindFacilityByIdPort findFacilityByIdPort;
    private final NetworkFacilityMapper networkFacilityMapper;
    
    @Override
    public NetworkFacilityInfo execute(UUID id) {
        return networkFacilityMapper.toInfo(
            findFacilityByIdPort.execute(id)
        );
    }
}
