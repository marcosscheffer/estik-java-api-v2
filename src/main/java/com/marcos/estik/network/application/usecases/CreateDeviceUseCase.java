package com.marcos.estik.network.application.usecases;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.marcos.estik.network.application.command.CreateDeviceCommand;
import com.marcos.estik.network.application.ports.in.CreateDevicePort;
import com.marcos.estik.network.application.ports.out.LoadNetworkFindFacilityByidPort;
import com.marcos.estik.network.application.ports.out.NetworkDevicePortRepositoryPort;
import com.marcos.estik.network.application.ports.out.NetworkDeviceRepositoryPort;
import com.marcos.estik.network.application.view.NetworkFacilityInfo;
import com.marcos.estik.network.application.view.NetworkDevicePortInfo;
import com.marcos.estik.network.application.view.NetworkDeviceView;
import com.marcos.estik.network.domain.NetworkDevice;
import com.marcos.estik.network.domain.NetworkDevicePort;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class CreateDeviceUseCase implements CreateDevicePort {

    private final NetworkDeviceRepositoryPort networkDeviceRepositoryPort;
    private final NetworkDevicePortRepositoryPort networkDevicePortRepositoryPort;
    private final LoadNetworkFindFacilityByidPort loadNetworkFindFacilityByidPort;

    @Override
    @Transactional
    public NetworkDeviceView execute(CreateDeviceCommand command) {
        NetworkFacilityInfo facility = loadNetworkFindFacilityByidPort.execute(command.facilityId());

        NetworkDevice networkDevice = NetworkDevice.create(
            command.name(), 
            command.quantityPorts(),
            command.ip(),
            command.mac() == null ? null : command.mac().replace("-", ":").toUpperCase(),
            facility.id()
        );
        List<NetworkDevicePort> ports = new ArrayList<>();
        for (int i = 1; i <= command.quantityPorts(); i++) {
            ports.add(NetworkDevicePort.create(networkDevice.getId(), i));
        }
        
        networkDeviceRepositoryPort.save(networkDevice);
        networkDevicePortRepositoryPort.saveAll(ports);
        return new NetworkDeviceView(
            networkDevice.getId(),
            networkDevice.getName(),
            networkDevice.getQuantityPorts(),
            networkDevice.getIp(),
            networkDevice.getMac(),
            networkDevice.getCreatedAt(),
            facility,
            ports.stream().map(this::toPortInfo).toList()
        );
    }

    private NetworkDevicePortInfo toPortInfo(NetworkDevicePort port) {
        return new NetworkDevicePortInfo(port.getId(), port.getPort(), null, null);
    }
}
