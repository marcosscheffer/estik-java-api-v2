package com.marcos.estik.network.adapter.in.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.marcos.estik.network.adapter.in.web.request.CreateDeviceRequest;
import com.marcos.estik.network.adapter.in.web.response.NetworkInterfaceSummaryResponse;
import com.marcos.estik.network.adapter.in.web.response.NetworkDeviceResponse;
import com.marcos.estik.network.adapter.in.web.response.NetworkDeviceSummaryResponse;
import com.marcos.estik.network.application.command.CreateDeviceCommand;
import com.marcos.estik.network.application.view.NetworkInterfaceView;
import com.marcos.estik.network.application.view.NetworkDeviceView;

@Mapper(componentModel = "spring")
public interface NetworkDeviceWebMapper {
    NetworkDeviceResponse toResponse(NetworkDeviceView networkDevice);
    
    NetworkDeviceSummaryResponse toSummaryResponse(NetworkDeviceView networkDevice);

    CreateDeviceCommand toCommand(CreateDeviceRequest request);

    @Mapping(target = "networkDevice", ignore = true)
    @Mapping(target = "port", ignore = true)
    NetworkInterfaceSummaryResponse toInterfaceSummaryResponse(NetworkInterfaceView networkInterface);

}
