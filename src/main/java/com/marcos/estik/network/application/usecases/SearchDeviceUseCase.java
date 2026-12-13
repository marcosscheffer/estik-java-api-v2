package com.marcos.estik.network.application.usecases;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.marcos.estik.network.application.ports.in.SearchDevicePort;
import com.marcos.estik.network.application.ports.out.LoadNetworkFindFacilityByidPort;
import com.marcos.estik.network.application.ports.out.NetworkDeviceRepositoryPort;
import com.marcos.estik.network.application.view.NetworkDeviceView;
import com.marcos.estik.network.domain.NetworkDevice;
import com.marcos.estik.shared.application.pagination.PageQuery;
import com.marcos.estik.shared.application.pagination.PageResult;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SearchDeviceUseCase implements SearchDevicePort {
    
    private final NetworkDeviceRepositoryPort networkDeviceRepositoryPort;
    private final LoadNetworkFindFacilityByidPort loadNetworkFindFacilityByidPort;

    @Override
    @Transactional(readOnly = true)
    public PageResult<NetworkDeviceView> execute(String name, UUID facilityId, PageQuery page) {
        PageResult<NetworkDevice> networkDevices = networkDeviceRepositoryPort.search(name, facilityId, page);
        return networkDevices.map(this::toView);
    }

    private NetworkDeviceView toView(NetworkDevice networkDevice) {
        return new NetworkDeviceView(
            networkDevice.getId(),
            networkDevice.getName(),
            networkDevice.getQuantityPorts(),
            networkDevice.getIp(),
            networkDevice.getMac(),
            networkDevice.getCreatedAt(),
            loadNetworkFindFacilityByidPort.execute(networkDevice.getFacilityId()),
            null
        );
    }
}
