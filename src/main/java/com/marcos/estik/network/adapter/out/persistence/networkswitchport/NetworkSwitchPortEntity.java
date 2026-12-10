package com.marcos.estik.network.adapter.out.persistence.networkswitchport;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "network_switch_ports")
@Getter
@Setter
public class NetworkSwitchPortEntity {
    @Id
    private UUID id;
    @Column(name = "network_switch_id")
    private UUID networkSwitchId;
    private Integer port;
}
