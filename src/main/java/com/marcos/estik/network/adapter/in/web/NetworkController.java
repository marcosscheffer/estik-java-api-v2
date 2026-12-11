package com.marcos.estik.network.adapter.in.web;

import java.net.URI;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import com.marcos.estik.network.adapter.in.web.mapper.NetworkInterfaceWebMapper;
import com.marcos.estik.network.adapter.in.web.mapper.NetworkSwitchWebMapper;
import com.marcos.estik.network.adapter.in.web.request.CreateInterfaceRequest;
import com.marcos.estik.network.adapter.in.web.request.CreateSwitchRequest;
import com.marcos.estik.network.adapter.in.web.response.NetworkInterfaceResponse;
import com.marcos.estik.network.adapter.in.web.response.NetworkInterfaceSummaryResponse;
import com.marcos.estik.network.adapter.in.web.response.NetworkSwitchResponse;
import com.marcos.estik.network.adapter.in.web.response.NetworkSwitchSummaryResponse;
import com.marcos.estik.network.application.ports.in.CreateInterfacePort;
import com.marcos.estik.network.application.ports.in.CreateSwitchPort;
import com.marcos.estik.network.application.ports.in.DeleteInterfaceByIdPort;
import com.marcos.estik.network.application.ports.in.DeleteSwitchByIdPort;
import com.marcos.estik.network.application.ports.in.FindInterfaceByIdPort;
import com.marcos.estik.network.application.ports.in.FindSwitchByIdPort;
import com.marcos.estik.network.application.ports.in.SearchInterfacePort;
import com.marcos.estik.network.application.ports.in.SearchSwitchPort;
import com.marcos.estik.network.application.view.NetworkInterfaceView;
import com.marcos.estik.network.application.view.NetworkSwitchView;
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

    private final CreateSwitchPort createSwitchPort;
    private final FindSwitchByIdPort findSwitchByIdPort;
    private final SearchSwitchPort searchSwitchPort;
    private final DeleteSwitchByIdPort deleteSwitchByIdPort;
    private final CreateInterfacePort createInterfacePort;
    private final FindInterfaceByIdPort findInterfaceByIdPort;
    private final SearchInterfacePort searchInterfacePort;
    private final DeleteInterfaceByIdPort deleteInterfaceByIdPort;
    private final NetworkSwitchWebMapper networkSwitchWebMapper;
    private final NetworkInterfaceWebMapper networkInterfaceWebMapper;
    
    @PostMapping("/switchs")
    public ResponseEntity<NetworkSwitchResponse> createSwitch(
        @RequestBody @Valid CreateSwitchRequest request,
        UriComponentsBuilder uriBuilder
    ) {
        NetworkSwitchView networkSwitch = createSwitchPort.execute(networkSwitchWebMapper.toCommand(request));
        URI uri = uriBuilder
            .path("/networks/switchs/{id}")
            .buildAndExpand(networkSwitch.id())
            .toUri();

        return ResponseEntity.created(uri).body(
            networkSwitchWebMapper.toResponse(networkSwitch)
        );
    }

    @GetMapping("/switchs/{id}")
    public ResponseEntity<NetworkSwitchResponse> getNetworkSwitch(
        @PathVariable UUID id
    ) {
        NetworkSwitchView networkSwitch = findSwitchByIdPort.execute(id);
        return ResponseEntity.ok(networkSwitchWebMapper.toResponse(networkSwitch));
    }

    @GetMapping("/switchs")
    public ResponseEntity<PageResult<NetworkSwitchSummaryResponse>> searchSwitch(
        @RequestParam(defaultValue = "") String name,
        @RequestParam(required = false) UUID facilityId,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "20") int size
    ) {
        PageResult<NetworkSwitchView> networkSwitchs = searchSwitchPort.execute(
            name, 
            facilityId, 
            new PageQuery(page, size)
        );

        return ResponseEntity.ok(
            networkSwitchs.map(networkSwitchWebMapper::toSummaryResponse)
        );
    }

    @DeleteMapping("/switchs/{id}")
    public ResponseEntity<Void> deleteSwitch(
        @PathVariable UUID id
    ) {
        deleteSwitchByIdPort.execute(id);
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
