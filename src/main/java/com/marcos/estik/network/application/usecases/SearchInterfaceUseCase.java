package com.marcos.estik.network.application.usecases;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.marcos.estik.network.application.ports.in.SearchInterfacePort;
import com.marcos.estik.network.application.ports.out.NetworkInterfaceRepositoryPort;
import com.marcos.estik.network.application.ports.out.NetworkDevicePortRepositoryPort;
import com.marcos.estik.network.application.ports.out.NetworkDeviceRepositoryPort;
import com.marcos.estik.network.application.ports.out.LoadNetworkFindComputerByIdPort;
import com.marcos.estik.network.application.ports.out.LoadNetworkFindFacilityByidPort;
import com.marcos.estik.network.application.view.NetworkInterfaceView;
import com.marcos.estik.network.application.view.NetworkDeviceInfo;
import com.marcos.estik.network.application.view.NetworkDevicePortInfo;
import com.marcos.estik.network.domain.NetworkInterface;
import com.marcos.estik.network.domain.NetworkDevice;
import com.marcos.estik.network.domain.NetworkDevicePort;
import com.marcos.estik.shared.application.pagination.PageQuery;
import com.marcos.estik.shared.application.pagination.PageResult;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SearchInterfaceUseCase implements SearchInterfacePort {
    
    private final NetworkInterfaceRepositoryPort networkInterfaceRepositoryPort;
    private final NetworkDevicePortRepositoryPort networkDevicePortRepositoryPort;
    private final NetworkDeviceRepositoryPort networkDeviceRepositoryPort;
    private final LoadNetworkFindComputerByIdPort loadNetworkFindComputerByIdPort;
    private final LoadNetworkFindFacilityByidPort loadNetworkFindFacilityByidPort;

    @Override
    @Transactional(readOnly = true)
    public PageResult<NetworkInterfaceView> execute(
        String equipament, 
        UUID computerId, 
        String ip, 
        String mac, 
        PageQuery page
    ) {
        PageResult<NetworkInterface> networkInterfaces = networkInterfaceRepositoryPort.search(
            equipament, 
            computerId,
            ip,
            mac,
            page
        );

        return networkInterfaces.map(this::toView);
    }

    private NetworkInterfaceView toView(NetworkInterface networkInterface) {
        return new NetworkInterfaceView(
            networkInterface.getId(),
            networkInterface.getComputerId() == null ? null : loadNetworkFindComputerByIdPort.execute(networkInterface.getComputerId()),
            networkInterface.getLinkedDeviceId() == null ? null : toDeviceInfo(networkDeviceRepositoryPort.findById(networkInterface.getLinkedDeviceId())),
            networkInterface.getLinkedDevicePortId() == null ? null : toPortInfo(networkDevicePortRepositoryPort.findById(networkInterface.getLinkedDevicePortId())),
            toPortInfo(networkDevicePortRepositoryPort.findById(networkInterface.getNetworkDevicePortId())),
            networkInterface.getEquipament(),
            networkInterface.getRamal(),
            networkInterface.getMac(),
            networkInterface.getIp(),
            networkInterface.getPoint(),
            networkInterface.getCreatedAt()
        );
    }

    private NetworkDevicePortInfo toPortInfo(NetworkDevicePort port) {
        return new NetworkDevicePortInfo(
            port.getId(),
            port.getPort(),
            toDeviceInfo(networkDeviceRepositoryPort.findById(port.getNetworkDeviceId())),
            null
        );
    }

    private NetworkDeviceInfo toDeviceInfo(NetworkDevice networkDevice) {
        if (networkDevice == null)
            return  null;

        return new NetworkDeviceInfo(
            networkDevice.getId(),
            networkDevice.getName(),
            networkDevice.getQuantityPorts(),
            networkDevice.getIp(),
            networkDevice.getMac(),
            networkDevice.getCreatedAt(),
            loadNetworkFindFacilityByidPort.execute(networkDevice.getFacilityId())
        );
    }
}
