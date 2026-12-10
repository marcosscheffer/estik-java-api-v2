package com.marcos.estik.network.application.usecases;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.marcos.estik.network.application.ports.in.FindSwitchByIdPort;
import com.marcos.estik.network.application.ports.out.NetworkInterfaceRepositoryPort;
import com.marcos.estik.network.application.ports.out.LoadNetworkFindComputerByIdPort;
import com.marcos.estik.network.application.ports.out.LoadNetworkFindFacilityByidPort;
import com.marcos.estik.network.application.ports.out.NetworkSwitchPortRepositoryPort;
import com.marcos.estik.network.application.ports.out.NetworkSwitchRepositoryPort;
import com.marcos.estik.network.application.view.NetworkInterfaceView;
import com.marcos.estik.network.application.view.NetworkSwitchPortInfo;
import com.marcos.estik.network.application.view.NetworkSwitchView;
import com.marcos.estik.network.domain.NetworkInterface;
import com.marcos.estik.network.domain.NetworkSwitch;
import com.marcos.estik.network.domain.NetworkSwitchPort;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FindSwitchByIdUseCase implements FindSwitchByIdPort {
    
    private final NetworkSwitchRepositoryPort switchRepositoryPort;
    private final NetworkSwitchPortRepositoryPort switchPortRepositoryPort;
    private final NetworkInterfaceRepositoryPort interfaceRepositoryPort;
    private final LoadNetworkFindFacilityByidPort loadNetworkFindFacilityByidPort;
    private final LoadNetworkFindComputerByIdPort loadNetworkFindComputerByIdPort;

    @Override
    @Transactional(readOnly = true)
    public NetworkSwitchView execute(UUID id) {
        NetworkSwitch networkSwitch = switchRepositoryPort.findById(id);
        return new NetworkSwitchView(
            networkSwitch.getId(),
            networkSwitch.getName(),
            networkSwitch.getQuantityPorts(),
            networkSwitch.getCreatedAt(),
            loadNetworkFindFacilityByidPort.execute(networkSwitch.getFacilityId()),
            switchPortRepositoryPort.findBySwitchId(id).stream().map(this::toPortInfo).toList()
        );
    }

    private NetworkSwitchPortInfo toPortInfo(NetworkSwitchPort port) {
        return new NetworkSwitchPortInfo(
            port.getId(), 
            port.getPort(),
            null,
            getInterfaceView(port.getId())
        );
    }

    private NetworkInterfaceView getInterfaceView(UUID portId) {
        NetworkInterface networkInterface = interfaceRepositoryPort.findByPortId(portId);
        return networkInterface == null ? null : new NetworkInterfaceView(
            networkInterface.getId(),
            networkInterface.getComputerId() == null ? null : loadNetworkFindComputerByIdPort.execute(networkInterface.getComputerId()),
            null,
            networkInterface.getEquipament(),
            networkInterface.getRamal(),
            networkInterface.getMac(),
            networkInterface.getIp(),
            networkInterface.getPoint(),
            networkInterface.getCreatedAt()
        );
    }

}
