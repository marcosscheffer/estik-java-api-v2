package com.marcos.estik.network.adapter.out.computer;

import java.util.UUID;

import org.springframework.stereotype.Component;

import com.marcos.estik.computer.application.ports.in.FindComputerByIdPort;
import com.marcos.estik.network.application.ports.out.LoadNetworkFindComputerByIdPort;
import com.marcos.estik.network.application.view.NetworkComputerInfo;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class LoadNetworkFindComputerByIdAdapter implements LoadNetworkFindComputerByIdPort {
    
    private final FindComputerByIdPort findComputerByIdPort;
    private final NetworkComputerMapper networkComputerMapper;
    
    @Override
    public NetworkComputerInfo execute(UUID computerId) {
        return networkComputerMapper.toInfo(
            findComputerByIdPort.execute(computerId)
        );
    }
}
