package com.marcos.estik.network.application.usecases;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.marcos.estik.network.application.ports.in.FindInterfaceByIdPort;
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

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class FindInterfaceByIdUseCase implements FindInterfaceByIdPort {

    private final NetworkInterfaceRepositoryPort networkInterfaceRepositoryPort;
    private final NetworkDevicePortRepositoryPort networkDevicePortRepositoryPort;
    private final NetworkDeviceRepositoryPort networkDeviceRepositoryPort;
    private final LoadNetworkFindComputerByIdPort loadNetworkFindComputerByIdPort;
    private final LoadNetworkFindFacilityByidPort loadNetworkFindFacilityByidPort;
    
    @Override
    @Transactional(readOnly = true)
    public NetworkInterfaceView execute(UUID id) {
        NetworkInterface networkInterface = networkInterfaceRepositoryPort.findById(id);
        return new NetworkInterfaceView(
            networkInterface.getId(),
            networkInterface.getComputerId() == null ? null : loadNetworkFindComputerByIdPort.execute(networkInterface.getComputerId()),
            networkInterface.getLinkedDeviceId() == null ? null : toDeviceInfo(networkDeviceRepositoryPort.findById(networkInterface.getLinkedDeviceId())),
            networkInterface.getLinkedDevicePortId() == null ? null :toPortInfo(networkDevicePortRepositoryPort.findById(networkInterface.getLinkedDevicePortId())),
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
