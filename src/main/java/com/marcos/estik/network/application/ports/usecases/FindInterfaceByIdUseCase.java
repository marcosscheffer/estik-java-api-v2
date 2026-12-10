package com.marcos.estik.network.application.ports.usecases;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.marcos.estik.network.application.ports.in.FindInterfaceByIdPort;
import com.marcos.estik.network.application.ports.out.InterfaceRepositoryPort;
import com.marcos.estik.network.application.ports.out.LoadNetworkFindComputerByIdPort;
import com.marcos.estik.network.application.view.NetworkInterfaceView;
import com.marcos.estik.network.domain.NetworkInterface;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class FindInterfaceByIdUseCase implements FindInterfaceByIdPort {

    private final InterfaceRepositoryPort interfaceRepositoryPort;
    private final LoadNetworkFindComputerByIdPort loadNetworkFindComputerByIdPort;
    
    @Override
    @Transactional(readOnly = true)
    public NetworkInterfaceView execute(UUID id) {
        NetworkInterface networkInterface = interfaceRepositoryPort.findById(id);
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
