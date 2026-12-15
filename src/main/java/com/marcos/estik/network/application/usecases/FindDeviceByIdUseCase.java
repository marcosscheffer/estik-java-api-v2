package com.marcos.estik.network.application.usecases;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.marcos.estik.network.application.ports.in.FindDeviceByIdPort;
import com.marcos.estik.network.application.ports.out.NetworkInterfaceRepositoryPort;
import com.marcos.estik.network.application.ports.out.LoadNetworkFindComputerByIdPort;
import com.marcos.estik.network.application.ports.out.LoadNetworkFindFacilityByidPort;
import com.marcos.estik.network.application.ports.out.NetworkDevicePortRepositoryPort;
import com.marcos.estik.network.application.ports.out.NetworkDeviceRepositoryPort;
import com.marcos.estik.network.application.view.NetworkInterfaceView;
import com.marcos.estik.network.application.view.NetworkDeviceInfo;
import com.marcos.estik.network.application.view.NetworkDevicePortInfo;
import com.marcos.estik.network.application.view.NetworkDeviceView;
import com.marcos.estik.network.domain.NetworkInterface;
import com.marcos.estik.network.domain.NetworkDevice;
import com.marcos.estik.network.domain.NetworkDevicePort;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FindDeviceByIdUseCase implements FindDeviceByIdPort {
    
    private final NetworkDeviceRepositoryPort networkDeviceRepositoryPort;
    private final NetworkDevicePortRepositoryPort networkDevicePortRepositoryPort;
    private final NetworkInterfaceRepositoryPort networkInterfaceRepositoryPort;
    private final LoadNetworkFindFacilityByidPort loadNetworkFindFacilityByidPort;
    private final LoadNetworkFindComputerByIdPort loadNetworkFindComputerByIdPort;

    @Override
    @Transactional(readOnly = true)
    public NetworkDeviceView execute(UUID id) {
        NetworkDevice networkDevice = networkDeviceRepositoryPort.findById(id);
        return new NetworkDeviceView(
            networkDevice.getId(),
            networkDevice.getName(),
            networkDevice.getQuantityPorts(),
            networkDevice.getIp(),
            networkDevice.getMac(),
            networkDevice.getCreatedAt(),
            loadNetworkFindFacilityByidPort.execute(networkDevice.getFacilityId()),
            networkDevicePortRepositoryPort.findByDeviceId(id).stream().map(this::toPortInfo).toList()
        );
    }

    private NetworkDevicePortInfo toPortInfo(NetworkDevicePort port) {
        return new NetworkDevicePortInfo(
            port.getId(), 
            port.getPort(),
            null,
            getInterfaceView(port.getId())
        );
    }

    private NetworkInterfaceView getInterfaceView(UUID portId) {
        NetworkInterface networkInterface = networkInterfaceRepositoryPort.findByPortId(portId);
        return networkInterface == null ? null : new NetworkInterfaceView(
            networkInterface.getId(),
            networkInterface.getComputerId() == null ? null : loadNetworkFindComputerByIdPort.execute(networkInterface.getComputerId()),
            networkInterface.getLinkedDeviceId() == null ? null : toDeviceInfo(networkDeviceRepositoryPort.findById(networkInterface.getLinkedDeviceId())),
            null,
            null,
            networkInterface.getEquipament(),
            networkInterface.getRamal(),
            networkInterface.getMac(),
            networkInterface.getIp(),
            networkInterface.getPoint(),
            networkInterface.getCreatedAt()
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
