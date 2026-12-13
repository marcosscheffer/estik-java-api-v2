package com.marcos.estik.network.adapter.out.persistence.networkdevice;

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
@Table(name = "network_devices")
@Getter
@Setter
public class NetworkDeviceEntity {
    @Id
    private UUID id;
    private String name;
    
    @Column(name = "quantity_ports")
    private Integer quantityPorts;

    private String ip;
    private String mac;

    @Column(name = "facility_id")
    private UUID facilityId;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt; 
}
