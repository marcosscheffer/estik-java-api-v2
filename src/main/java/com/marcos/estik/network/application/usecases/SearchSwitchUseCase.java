package com.marcos.estik.network.application.usecases;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.marcos.estik.network.application.ports.in.SearchSwitchPort;
import com.marcos.estik.network.application.ports.out.LoadNetworkFindFacilityByidPort;
import com.marcos.estik.network.application.ports.out.NetworkSwitchRepositoryPort;
import com.marcos.estik.network.application.view.NetworkSwitchView;
import com.marcos.estik.network.domain.NetworkSwitch;
import com.marcos.estik.shared.application.pagination.PageQuery;
import com.marcos.estik.shared.application.pagination.PageResult;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SearchSwitchUseCase implements SearchSwitchPort {
    
    private final NetworkSwitchRepositoryPort switchRepositoryPort;
    private final LoadNetworkFindFacilityByidPort loadNetworkFindFacilityByidPort;

    @Override
    @Transactional(readOnly = true)
    public PageResult<NetworkSwitchView> execute(String name, UUID facilityId, PageQuery page) {
        PageResult<NetworkSwitch> networkSwitchs = switchRepositoryPort.search(name, facilityId, page);
        return networkSwitchs.map(this::toView);
    }

    private NetworkSwitchView toView(NetworkSwitch networkSwitch) {
        return new NetworkSwitchView(
            networkSwitch.getId(),
            networkSwitch.getName(),
            networkSwitch.getQuantityPorts(),
            networkSwitch.getCreatedAt(),
            loadNetworkFindFacilityByidPort.execute(networkSwitch.getFacilityId()),
            null
        );
    }
}
