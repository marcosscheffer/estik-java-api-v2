package com.marcos.estik.network.adapter.out.persistence.networkinterface;

import java.time.Instant;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "network_interfaces")
@Getter
@Setter
public class NetworkInterfaceEntity {
    @Id
    private UUID id;
    
    @Column(name = "computer_id")
    private UUID computerId;

    @Column(name = "network_device_port_id")
    private UUID networkDevicePortId;

    
    @Column(name = "linked_device_id")
    private UUID linkedDeviceId;
    
    @Column(name = "linked_device_port_id")
    private UUID linkedDevicePortId;
    
    private String equipament;
    private String ramal;
    private String mac;
    private String point;
    private String ip;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

}
