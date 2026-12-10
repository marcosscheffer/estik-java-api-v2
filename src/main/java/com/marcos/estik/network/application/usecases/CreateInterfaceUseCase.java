package com.marcos.estik.network.application.usecases;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.marcos.estik.network.application.command.CreateInterfaceCommand;
import com.marcos.estik.network.application.ports.in.CreateInterfacePort;
import com.marcos.estik.network.application.ports.out.NetworkInterfaceRepositoryPort;
import com.marcos.estik.network.application.ports.out.LoadNetworkFindComputerByIdPort;
import com.marcos.estik.network.application.ports.out.LoadNetworkFindFacilityByidPort;
import com.marcos.estik.network.application.ports.out.NetworkSwitchPortRepositoryPort;
import com.marcos.estik.network.application.ports.out.NetworkSwitchRepositoryPort;
import com.marcos.estik.network.application.view.NetworkComputerInfo;
import com.marcos.estik.network.application.view.NetworkInterfaceView;
import com.marcos.estik.network.application.view.NetworkSwitchInfo;
import com.marcos.estik.network.application.view.NetworkSwitchPortInfo;
import com.marcos.estik.network.domain.NetworkInterface;
import com.marcos.estik.network.domain.NetworkSwitch;
import com.marcos.estik.network.domain.NetworkSwitchPort;
import com.marcos.estik.network.domain.exception.PortAlreadyInUseException;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class CreateInterfaceUseCase implements CreateInterfacePort {

    private final NetworkInterfaceRepositoryPort networkInterfaceRepositoryPort;
    private final NetworkSwitchPortRepositoryPort networkSwitchPortRepositoryPort;
    private final NetworkSwitchRepositoryPort networkSwitchRepositoryPort;
    private final LoadNetworkFindComputerByIdPort loadNetworkFindComputerByIdPort;
    private final LoadNetworkFindFacilityByidPort loadNetworkFindFacilityByidPort;

    @Override
    @Transactional
    public NetworkInterfaceView execute(CreateInterfaceCommand command) {
        NetworkComputerInfo computer = command.computerId() == null ? null : loadNetworkFindComputerByIdPort.execute(command.computerId());
        NetworkSwitchPort switchPort = networkSwitchPortRepositoryPort.findById(command.networkSwitchPortId());
        String mac = command.mac() == null || command.mac().isBlank() 
            ? null
            : command.mac().toUpperCase().replace("-", ":");

        if (networkInterfaceRepositoryPort.findByPortId(switchPort.getId()) != null) {
            throw new PortAlreadyInUseException("This port is already in use");
        }
        

        NetworkInterface networkInterface = NetworkInterface.create(
            command.computerId(),
            switchPort.getId(),
            computer == null ? command.equipament() : computer.name(),
            command.ramal(),
            mac,
            command.point(),
            command.ip()
        );

        networkInterfaceRepositoryPort.save(networkInterface);


        return new NetworkInterfaceView(
            networkInterface.getId(),
            computer,
            toPortInfo(switchPort),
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
