package com.marcos.estik.network.application.usecases;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.marcos.estik.network.application.command.CreateSwitchCommand;
import com.marcos.estik.network.application.ports.in.CreateSwitchPort;
import com.marcos.estik.network.application.ports.out.LoadNetworkFindFacilityByidPort;
import com.marcos.estik.network.application.ports.out.NetworkSwitchPortRepositoryPort;
import com.marcos.estik.network.application.ports.out.NetworkSwitchRepositoryPort;
import com.marcos.estik.network.application.view.NetworkFacilityInfo;
import com.marcos.estik.network.application.view.NetworkSwitchPortInfo;
import com.marcos.estik.network.application.view.NetworkSwitchView;
import com.marcos.estik.network.domain.NetworkSwitch;
import com.marcos.estik.network.domain.NetworkSwitchPort;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class CreateSwitchUseCase implements CreateSwitchPort {

    private final NetworkSwitchRepositoryPort switchRepositoryPort;
    private final NetworkSwitchPortRepositoryPort switchPortRepositoryPort;
    private final LoadNetworkFindFacilityByidPort loadNetworkFindFacilityByidPort;

    @Override
    @Transactional
    public NetworkSwitchView execute(CreateSwitchCommand command) {
        NetworkFacilityInfo facility = loadNetworkFindFacilityByidPort.execute(command.facilityId());
        NetworkSwitch networkSwitch = NetworkSwitch.create(
            command.name(), 
            command.quantityPorts(), 
            facility.id()
        );
        List<NetworkSwitchPort> ports = new ArrayList<>();
        for (int i = 1; i <= command.quantityPorts(); i++) {
            ports.add(NetworkSwitchPort.create(networkSwitch.getId(), i));
        }
        
        switchRepositoryPort.save(networkSwitch);
        ports.forEach(port -> switchPortRepositoryPort.save(port));
        return new NetworkSwitchView(
            networkSwitch.getId(),
            networkSwitch.getName(),
            networkSwitch.getQuantityPorts(),
            networkSwitch.getCreatedAt(),
            facility,
            ports.stream().map(this::toPortInfo).toList()
        );
    }

    private NetworkSwitchPortInfo toPortInfo(NetworkSwitchPort port) {
        return new NetworkSwitchPortInfo(port.getId(), port.getPort(), null, null);
    }
}
