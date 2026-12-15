package com.marcos.estik.network.application.usecases;


import java.util.UUID;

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

        NetworkComputerInfo computer = command.computerId() == null ? null : loadNetworkFindComputerByIdPort.execute(command.computerId());
        NetworkDevice linkedNetworkDevice = command.linkedDeviceId() == null ? null : networkDeviceRepositoryPort.findById(command.linkedDeviceId());

        if (
            (command.ip() == null || command.ip().isBlank()) 
            && (linkedNetworkDevice == null || linkedNetworkDevice.getIp() == null || linkedNetworkDevice.getIp().isBlank())
        ) {
            throw new InterfaceInvalidException("Necessary inform IP in request or in device");
        }
        if (
            (computer == null && (command.equipament() == null || command.equipament().isBlank())) 
            && (linkedNetworkDevice == null || linkedNetworkDevice.getName() == null || linkedNetworkDevice.getName().isBlank())
        ) {
            throw new InterfaceInvalidException("Necessary name in request or in device/computer");
        }
        if (
            (command.mac() == null || command.mac().isBlank())
            && (linkedNetworkDevice == null || linkedNetworkDevice.getMac() == null || linkedNetworkDevice.getMac().isBlank())
        ) {
            throw new InterfaceInvalidException("Necessary mac in request or in device");
        }

        String ip = (linkedNetworkDevice == null || linkedNetworkDevice.getIp() == null)
            ? command.ip()
            : linkedNetworkDevice.getIp();

        String equipament = (linkedNetworkDevice == null || linkedNetworkDevice.getName() == null)
            ? computer == null ? command.equipament() : computer.name()
            : linkedNetworkDevice.getName();

        String mac = (linkedNetworkDevice == null || linkedNetworkDevice.getMac() == null)
            ? command.mac()
            : linkedNetworkDevice.getMac();

        NetworkDevicePort devicePort = verifyDevicePort(command.networkDevicePortId());
        NetworkDevicePort linkedDevicePort = command.linkedDevicePortId() == null ? null : verifyDevicePort(command.linkedDevicePortId());

        if (linkedDevicePort != null && !linkedDevicePort.getNetworkDeviceId().equals(command.linkedDeviceId()))
            throw new InterfaceInvalidException("Linked port does not belong to linked device");
        if (devicePort.getNetworkDeviceId().equals(command.linkedDeviceId()))
            throw new InterfaceInvalidException("Device cannot be linked to itself");

        NetworkInterface networkInterface = NetworkInterface.create(
            command.computerId(),
            command.linkedDeviceId(),
            linkedDevicePort == null ? null : linkedDevicePort.getId(),
            devicePort.getId(),
            equipament,
            command.ramal(),
            mac.toUpperCase().replace("-", ":"),
            command.point(),
            ip
        );

        networkInterfaceRepositoryPort.save(networkInterface);

        return new NetworkInterfaceView(
            networkInterface.getId(),
            computer,
            toDeviceInfo(linkedNetworkDevice),
            linkedDevicePort == null ? null : toPortInfo(linkedDevicePort),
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
            networkDevice.getIp(),
            networkDevice.getMac(),
            networkDevice.getCreatedAt(),
            loadNetworkFindFacilityByidPort.execute(networkDevice.getFacilityId())
        );
    }

    private NetworkDevicePort verifyDevicePort(UUID networkDevicePortId) {
        NetworkDevicePort devicePort = networkDevicePortRepositoryPort.findById(networkDevicePortId);
        if (networkInterfaceRepositoryPort.existsByNetworkDevicePortIdOrLinkedDevicePortId(devicePort.getId())) {
            throw new PortAlreadyInUseException("This port already in use");
        }

        return devicePort;
    }
}
