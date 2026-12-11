package com.marcos.estik.network.adapter.out.persistence.networkdeviceport;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "network_Device_ports")
@Getter
@Setter
public class NetworkDevicePortEntity {
    @Id
    private UUID id;
    @Column(name = "network_Device_id")
    private UUID networkDeviceId;
    private Integer port;
}
