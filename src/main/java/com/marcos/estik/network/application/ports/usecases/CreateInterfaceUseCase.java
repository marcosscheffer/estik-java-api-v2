package com.marcos.estik.network.application.ports.usecases;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.marcos.estik.network.application.command.CreateInterfaceCommand;
import com.marcos.estik.network.application.ports.in.CreateInterfacePort;
import com.marcos.estik.network.application.ports.out.InterfaceRepositoryPort;
import com.marcos.estik.network.application.ports.out.LoadNetworkFindComputerByIdPort;
import com.marcos.estik.network.application.ports.out.SwitchPortRepositoryPort;
import com.marcos.estik.network.application.view.NetworkComputerInfo;
import com.marcos.estik.network.application.view.NetworkInterfaceView;
import com.marcos.estik.network.domain.NetworkInterface;
import com.marcos.estik.network.domain.NetworkSwitchPort;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class CreateInterfaceUseCase implements CreateInterfacePort {

    private final InterfaceRepositoryPort interfaceRepositoryPort;
    private final SwitchPortRepositoryPort switchPortRepositoryPort;
    private final LoadNetworkFindComputerByIdPort loadNetworkFindComputerByIdPort;

    @Override
    @Transactional
    public NetworkInterfaceView execute(CreateInterfaceCommand command) {
        NetworkComputerInfo computer = loadNetworkFindComputerByIdPort.execute(command.computerId());
        NetworkSwitchPort switchPort = switchPortRepositoryPort.findById(command.networkSwitchPortId());

        NetworkInterface networkInterface = NetworkInterface.create(
            command.computerId(),
            switchPort.getId(),
            command.computerId() != null ? computer.name() : command.equipament(),
            command.connection(),
            command.ramal(),
            command.mac(),
            command.point(),
            command.ip()
        );

        interfaceRepositoryPort.save(networkInterface);
        return new NetworkInterfaceView(
            networkInterface.getId(),
            computer,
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
