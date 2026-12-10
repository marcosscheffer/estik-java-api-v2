package com.marcos.estik.network.application.ports.usecases;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.marcos.estik.network.application.ports.in.FindSwitchByIdPort;
import com.marcos.estik.network.application.ports.out.InterfaceRepositoryPort;
import com.marcos.estik.network.application.ports.out.LoadNetworkFindComputerByIdPort;
import com.marcos.estik.network.application.ports.out.SwitchPortRepositoryPort;
import com.marcos.estik.network.application.ports.out.SwitchRepositoryPort;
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
    
    private final SwitchRepositoryPort switchRepositoryPort;
    private final SwitchPortRepositoryPort switchPortRepositoryPort;
    private final InterfaceRepositoryPort interfaceRepositoryPort;
    private final LoadNetworkFindComputerByIdPort loadNetworkFindComputerByIdPort;

    @Override
    @Transactional(readOnly = true)
    public NetworkSwitchView execute(UUID id) {
        NetworkSwitch networkSwitch = switchRepositoryPort.findById(id);
        return new NetworkSwitchView(
            networkSwitch,
            switchPortRepositoryPort.findBySwitchId(id).stream().map(this::toPortInfo).toList()
        );
    }

    private NetworkSwitchPortInfo toPortInfo(NetworkSwitchPort port) {
        return new NetworkSwitchPortInfo(
            port.getId(), 
            port.getPort(), 
            getInterfaceView(port.getId())
        );
    }

    private NetworkInterfaceView getInterfaceView(UUID portId) {
        NetworkInterface networkInterface = interfaceRepositoryPort.findByPortId(portId);
        return new NetworkInterfaceView(
            networkInterface.getId(),
            loadNetworkFindComputerByIdPort.execute(networkInterface.getComputerId()),
            networkInterface.getEquipament(),
            networkInterface.getConnection(),
            networkInterface.getRamal(),
            networkInterface.getMac(),
            networkInterface.getIp(),
            networkInterface.getCreatedAt(),
            networkInterface.getUpdatedAt()
        );
    }
}
