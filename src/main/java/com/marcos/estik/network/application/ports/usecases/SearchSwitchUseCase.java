package com.marcos.estik.network.application.ports.usecases;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.marcos.estik.network.application.ports.in.SearchSwitchPort;
import com.marcos.estik.network.application.ports.out.LoadNetworkFindFacilityByidPort;
import com.marcos.estik.network.application.ports.out.SwitchRepositoryPort;
import com.marcos.estik.network.application.view.NetworkSwitchView;
import com.marcos.estik.network.domain.NetworkSwitch;
import com.marcos.estik.shared.application.pagination.PageQuery;
import com.marcos.estik.shared.application.pagination.PageResult;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SearchSwitchUseCase implements SearchSwitchPort {
    
    private final SwitchRepositoryPort switchRepositoryPort;
    private final LoadNetworkFindFacilityByidPort loadNetworkFindFacilityByidPort;

    @Override
    @Transactional(readOnly = true)
    public PageResult<NetworkSwitchView> execute(String name, PageQuery page) {
        PageResult<NetworkSwitch> networkSwitchs = switchRepositoryPort.search(name, page);
        return networkSwitchs.map(this::toView);
    }

    private NetworkSwitchView toView(NetworkSwitch networkSwitch) {
        return new NetworkSwitchView(
            networkSwitch,
            loadNetworkFindFacilityByidPort.execute(networkSwitch.getFacilityId()),
            null);
    }
}
