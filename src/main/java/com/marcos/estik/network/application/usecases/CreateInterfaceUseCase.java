package com.marcos.estik.network.application.usecases;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.marcos.estik.network.application.command.CreateInterfaceCommand;
import com.marcos.estik.network.application.ports.in.CreateInterfacePort;
import com.marcos.estik.network.application.ports.out.NetworkInterfaceRepositoryPort;
import com.marcos.estik.network.application.ports.out.LoadNetworkFindComputerByIdPort;
import com.marcos.estik.network.application.ports.out.LoadNetworkFindFacilityByidPort;
import com.marcos.estik.network.application.ports.out.NetworkDevicePortRepositoryPort;
import com.marcos.estik.network.application.ports.out.NetworkDeviceRepositoryPort;
import com.marcos.estik.network.application.view.NetworkComputerInfo;
import com.marcos.estik.network.application.view.NetworkInterfaceView;
import com.marcos.estik.network.application.view.NetworkDeviceInfo;
import com.marcos.estik.network.application.view.NetworkDevicePortInfo;
import com.marcos.estik.network.domain.NetworkInterface;
import com.marcos.estik.network.domain.NetworkDevice;
import com.marcos.estik.network.domain.NetworkDevicePort;
import com.marcos.estik.network.domain.exception.InterfaceInvalidException;
import com.marcos.estik.network.domain.exception.PortAlreadyInUseException;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class CreateInterfaceUseCase implements CreateInterfacePort {

    private final NetworkInterfaceRepositoryPort networkInterfaceRepositoryPort;
    private final NetworkDevicePortRepositoryPort networkDevicePortRepositoryPort;
    private final NetworkDeviceRepositoryPort networkDeviceRepositoryPort;
    private final LoadNetworkFindComputerByIdPort loadNetworkFindComputerByIdPort;
    private final LoadNetworkFindFacilityByidPort loadNetworkFindFacilityByidPort;

    @Override
    @Transactional
    public NetworkInterfaceView execute(CreateInterfaceCommand command) {
        if (command.computerId() != null && command.linkedDeviceId() != null) {
            throw new InterfaceInvalidException("interface invalid");
        }
        NetworkComputerInfo computer = null;
        NetworkDevice networkDevice = null;
        NetworkDevicePort devicePort = networkDevicePortRepositoryPort.findById(command.networkDevicePortId());
        String equipament = "";
        String mac = command.mac() == null || command.mac().isBlank() 
            ? null
            : command.mac().toUpperCase().replace("-", ":");

        if (networkInterfaceRepositoryPort.findByPortId(devicePort.getId()) != null) {
            throw new PortAlreadyInUseException("This port is already in use");
        }

        if (command.computerId() != null) {
            computer = command.computerId() == null ? null : loadNetworkFindComputerByIdPort.execute(command.computerId());
            equipament = computer == null ? null : computer.name();
        } else if(command.linkedDeviceId() != null) {
            networkDevice = networkDeviceRepositoryPort.findById(command.linkedDeviceId());
            if (networkDevice.getId().equals(devicePort.getNetworkDeviceId())) {
                throw new InterfaceInvalidException("A device cannot be linked to itself");
            }
            equipament = networkDevice.getName();
        } else {
            if (command.equipament() == null || command.equipament().isBlank()) {
                throw new InterfaceInvalidException("interface invalid");
            }

            equipament = command.equipament();
        }

        NetworkInterface networkInterface = NetworkInterface.create(
            command.computerId(),
            command.linkedDeviceId(),
            devicePort.getId(),
            equipament,
            command.ramal(),
            mac,
            command.point(),
            command.ip()
        );

        networkInterfaceRepositoryPort.save(networkInterface);


        return new NetworkInterfaceView(
            networkInterface.getId(),
            computer,
            toDeviceInfo(networkDevice),
            toPortInfo(devicePort),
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
            networkDevice.getCreatedAt(),
            loadNetworkFindFacilityByidPort.execute(networkDevice.getFacilityId())
        );
    }
}
