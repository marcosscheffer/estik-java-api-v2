package com.marcos.estik.network.adapter.in.web;

import java.net.URI;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import com.marcos.estik.network.adapter.in.web.mapper.NetworkInterfaceWebMapper;
import com.marcos.estik.network.adapter.in.web.mapper.NetworkDeviceWebMapper;
import com.marcos.estik.network.adapter.in.web.request.CreateInterfaceRequest;
import com.marcos.estik.network.adapter.in.web.request.CreateDeviceRequest;
import com.marcos.estik.network.adapter.in.web.response.NetworkInterfaceResponse;
import com.marcos.estik.network.adapter.in.web.response.NetworkInterfaceSummaryResponse;
import com.marcos.estik.network.adapter.in.web.response.NetworkDeviceResponse;
import com.marcos.estik.network.adapter.in.web.response.NetworkDeviceSummaryResponse;
import com.marcos.estik.network.application.ports.in.CreateInterfacePort;
import com.marcos.estik.network.application.ports.in.CreateDevicePort;
import com.marcos.estik.network.application.ports.in.DeleteInterfaceByIdPort;
import com.marcos.estik.network.application.ports.in.DeleteDeviceByIdPort;
import com.marcos.estik.network.application.ports.in.FindInterfaceByIdPort;
import com.marcos.estik.network.application.ports.in.FindDeviceByIdPort;
import com.marcos.estik.network.application.ports.in.SearchInterfacePort;
import com.marcos.estik.network.application.ports.in.SearchDevicePort;
import com.marcos.estik.network.application.view.NetworkInterfaceView;
import com.marcos.estik.network.application.view.NetworkDeviceView;
import com.marcos.estik.shared.application.pagination.PageQuery;
import com.marcos.estik.shared.application.pagination.PageResult;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("/networks")
@RequiredArgsConstructor
public class NetworkController {

    private final CreateDevicePort createDevicePort;
    private final FindDeviceByIdPort findDeviceByIdPort;
    private final SearchDevicePort searchDevicePort;
    private final DeleteDeviceByIdPort deleteDeviceByIdPort;
    private final CreateInterfacePort createInterfacePort;
    private final FindInterfaceByIdPort findInterfaceByIdPort;
    private final SearchInterfacePort searchInterfacePort;
    private final DeleteInterfaceByIdPort deleteInterfaceByIdPort;
    private final NetworkDeviceWebMapper networkDeviceWebMapper;
    private final NetworkInterfaceWebMapper networkInterfaceWebMapper;
    
    @PostMapping("/devices")
    public ResponseEntity<NetworkDeviceResponse> createdevice(
        @RequestBody @Valid CreateDeviceRequest request,
        UriComponentsBuilder uriBuilder
    ) {
        NetworkDeviceView networkDevice = createDevicePort.execute(networkDeviceWebMapper.toCommand(request));
        URI uri = uriBuilder
            .path("/networks/devices/{id}")
            .buildAndExpand(networkDevice.id())
            .toUri();

        return ResponseEntity.created(uri).body(
            networkDeviceWebMapper.toResponse(networkDevice)
        );
    }

    @GetMapping("/devices/{id}")
    public ResponseEntity<NetworkDeviceResponse> getNetworkDevice(
        @PathVariable UUID id
    ) {
        NetworkDeviceView networkDevice = findDeviceByIdPort.execute(id);
        return ResponseEntity.ok(networkDeviceWebMapper.toResponse(networkDevice));
    }

    @GetMapping("/devices")
    public ResponseEntity<PageResult<NetworkDeviceSummaryResponse>> searchDevice(
        @RequestParam(defaultValue = "") String name,
        @RequestParam(required = false) UUID facilityId,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "20") int size
    ) {
        PageResult<NetworkDeviceView> networkDevices = searchDevicePort.execute(
            name, 
            facilityId, 
            new PageQuery(page, size)
        );

        return ResponseEntity.ok(
            networkDevices.map(networkDeviceWebMapper::toSummaryResponse)
        );
    }

    @DeleteMapping("/devices/{id}")
    public ResponseEntity<Void> deleteDevice(
        @PathVariable UUID id
    ) {
        deleteDeviceByIdPort.execute(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/interfaces")
    public ResponseEntity<NetworkInterfaceResponse> createNetworkInterface(
        @RequestBody @Valid CreateInterfaceRequest request,
        UriComponentsBuilder uriBuilder
    ) {
        NetworkInterfaceView networkInterface = createInterfacePort.execute(networkInterfaceWebMapper.toCommand(request));
        URI uri = uriBuilder
            .path("/networks/interfaces/{id}")
            .buildAndExpand(networkInterface.id())
            .toUri();
        return ResponseEntity.created(uri).body(
            networkInterfaceWebMapper.toResponse(networkInterface)
        );
    }

    @GetMapping("/interfaces/{id}")
    public ResponseEntity<NetworkInterfaceResponse> getNetworkInterface(
        @PathVariable UUID id
    ) {
        NetworkInterfaceView networkInterface = findInterfaceByIdPort.execute(id);
        return ResponseEntity.ok(
            networkInterfaceWebMapper.toResponse(networkInterface)
        );
    }

    @GetMapping("/interfaces")
    public ResponseEntity<PageResult<NetworkInterfaceSummaryResponse>> searchNetworkInterface(
        @RequestParam(defaultValue = "") String equipament,
        @RequestParam(required = false) UUID computerId,
        @RequestParam(defaultValue = "") String ip,
        @RequestParam(defaultValue = "") String mac,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "20") int size
    ) {
        PageResult<NetworkInterfaceView> networkInterfaces = searchInterfacePort.execute(
            equipament,
            computerId,
            ip,
            mac,
            new PageQuery(page, size)
        );

        return ResponseEntity.ok(
            networkInterfaces.map(
                networkInterfaceWebMapper::toSummaryResponse
            )
        );
    }

    @DeleteMapping("/interfaces/{id}")
    public ResponseEntity<Void> deleteNetworkInterface(
        @PathVariable UUID id
    ) {
        deleteInterfaceByIdPort.execute(id);
        return ResponseEntity.noContent().build();
    }
}
