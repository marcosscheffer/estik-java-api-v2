package com.marcos.estik.network.adapter.in.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.marcos.estik.network.adapter.in.web.request.CreateInterfaceRequest;
import com.marcos.estik.network.adapter.in.web.response.NetworkInterfaceResponse;
import com.marcos.estik.network.adapter.in.web.response.NetworkInterfaceSummaryResponse;
import com.marcos.estik.network.application.command.CreateInterfaceCommand;
import com.marcos.estik.network.application.view.NetworkInterfaceView;

@Mapper(componentModel = "spring")
public interface NetworkInterfaceWebMapper {

    NetworkInterfaceResponse toResponse(NetworkInterfaceView networkInterface);

    @Mapping(target = "networkSwitch", source = "networkSwitchPort.networkSwitch")
    @Mapping(target = "port", source = "networkSwitchPort.port")
    NetworkInterfaceSummaryResponse toSummaryResponse(NetworkInterfaceView networkInterfaceView);

    CreateInterfaceCommand toCommand(CreateInterfaceRequest request);
    
}
