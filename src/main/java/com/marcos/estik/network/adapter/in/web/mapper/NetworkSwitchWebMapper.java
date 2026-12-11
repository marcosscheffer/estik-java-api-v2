package com.marcos.estik.network.adapter.in.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.marcos.estik.network.adapter.in.web.request.CreateSwitchRequest;
import com.marcos.estik.network.adapter.in.web.response.NetworkInterfaceSummaryResponse;
import com.marcos.estik.network.adapter.in.web.response.NetworkSwitchResponse;
import com.marcos.estik.network.adapter.in.web.response.NetworkSwitchSummaryResponse;
import com.marcos.estik.network.application.command.CreateSwitchCommand;
import com.marcos.estik.network.application.view.NetworkInterfaceView;
import com.marcos.estik.network.application.view.NetworkSwitchView;

@Mapper(componentModel = "spring")
public interface NetworkSwitchWebMapper {
    NetworkSwitchResponse toResponse(NetworkSwitchView networkSwitch);
    
    NetworkSwitchSummaryResponse toSummaryResponse(NetworkSwitchView networkSwitch);

    CreateSwitchCommand toCommand(CreateSwitchRequest request);

    @Mapping(target = "networkSwitch", ignore = true)
    @Mapping(target = "port", ignore = true)
    NetworkInterfaceSummaryResponse toInterfaceSummaryResponse(NetworkInterfaceView networkInterface);

}
