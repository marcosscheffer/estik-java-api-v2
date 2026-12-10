package com.marcos.estik.network.application.usecases;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.marcos.estik.network.application.ports.in.FindInterfaceByIdPort;
import com.marcos.estik.network.application.ports.out.NetworkInterfaceRepositoryPort;
import com.marcos.estik.network.application.ports.out.NetworkSwitchPortRepositoryPort;
import com.marcos.estik.network.application.ports.out.NetworkSwitchRepositoryPort;
import com.marcos.estik.network.application.ports.out.LoadNetworkFindComputerByIdPort;
import com.marcos.estik.network.application.ports.out.LoadNetworkFindFacilityByidPort;
import com.marcos.estik.network.application.view.NetworkInterfaceView;
import com.marcos.estik.network.application.view.NetworkSwitchInfo;
import com.marcos.estik.network.application.view.NetworkSwitchPortInfo;
import com.marcos.estik.network.domain.NetworkInterface;
import com.marcos.estik.network.domain.NetworkSwitch;
import com.marcos.estik.network.domain.NetworkSwitchPort;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class FindInterfaceByIdUseCase implements FindInterfaceByIdPort {

    private final NetworkInterfaceRepositoryPort interfaceRepositoryPort;
    private final NetworkSwitchPortRepositoryPort networkSwitchPortRepositoryPort;
    private final NetworkSwitchRepositoryPort networkSwitchRepositoryPort;
    private final LoadNetworkFindComputerByIdPort loadNetworkFindComputerByIdPort;
    private final LoadNetworkFindFacilityByidPort loadNetworkFindFacilityByidPort;
    
    @Override
    @Transactional(readOnly = true)
    public NetworkInterfaceView execute(UUID id) {
        NetworkInterface networkInterface = interfaceRepositoryPort.findById(id);
        return new NetworkInterfaceView(
            networkInterface.getId(),
            networkInterface.getComputerId() == null ? null : loadNetworkFindComputerByIdPort.execute(networkInterface.getComputerId()),
            toPortInfo(networkSwitchPortRepositoryPort.findById(networkInterface.getNetworkSwitchPortId())),
            networkInterface.getEquipament(),
            networkInterface.getRamal(),
            networkInterface.getMac(),
            networkInterface.getIp(),
            networkInterface.getPoint(),
            networkInterface.getCreatedAt()
        );
    }

    private NetworkSwitchPortInfo toPortInfo(NetworkSwitchPort port) {
        return new NetworkSwitchPortInfo(
            port.getId(),
            port.getPort(),
            toSwitchInfo(networkSwitchRepositoryPort.findById(port.getNetworkSwitchId())),
            null
        );
    }

    private NetworkSwitchInfo toSwitchInfo(NetworkSwitch networkSwitch) {
        return new NetworkSwitchInfo(
            networkSwitch.getId(),
            networkSwitch.getName(),
            networkSwitch.getQuantityPorts(),
            networkSwitch.getCreatedAt(),
            loadNetworkFindFacilityByidPort.execute(networkSwitch.getFacilityId())
        );
    }
    
}
