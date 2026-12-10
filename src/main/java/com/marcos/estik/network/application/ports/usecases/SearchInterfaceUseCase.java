package com.marcos.estik.network.application.ports.usecases;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.marcos.estik.network.application.command.SearchInterfaceCommand;
import com.marcos.estik.network.application.ports.in.SearchInterfacePort;
import com.marcos.estik.network.application.ports.out.InterfaceRepositoryPort;
import com.marcos.estik.network.application.ports.out.LoadNetworkFindComputerByIdPort;
import com.marcos.estik.network.application.view.NetworkInterfaceView;
import com.marcos.estik.network.domain.NetworkInterface;
import com.marcos.estik.shared.application.pagination.PageQuery;
import com.marcos.estik.shared.application.pagination.PageResult;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SearchInterfaceUseCase implements SearchInterfacePort {
    
    private final InterfaceRepositoryPort interfaceRepositoryPort;
    private final LoadNetworkFindComputerByIdPort loadNetworkFindComputerByIdPort;

    @Override
    @Transactional(readOnly = true)
    public PageResult<NetworkInterfaceView> execute(SearchInterfaceCommand command, PageQuery page) {
        PageResult<NetworkInterface> networkInterfaces = interfaceRepositoryPort.search(
            command.equipament(), 
            command.connection(), 
            page
        );

        return networkInterfaces.map(this::toView);
    }

    private NetworkInterfaceView toView(NetworkInterface networkInterface) {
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
