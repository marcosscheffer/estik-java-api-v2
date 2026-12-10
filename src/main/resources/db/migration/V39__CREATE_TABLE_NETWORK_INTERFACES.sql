CREATE TABLE network_interfaces (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    computer_id UUID REFERENCES computers(id) ON DELETE CASCADE,
    network_switch_port_id UUID NOT NULL UNIQUE REFERENCES network_switch_ports(id) ON DELETE RESTRICT,
    equipament VARCHAR(100) NOT NULL,
    ramal VARCHAR(10),
    mac VARCHAR(17) NOT NULL,
    point VARCHAR(10) NOT NULL,
    ip VARCHAR(15) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT now(),

    CONSTRAINT ck_network_interfaces_mac CHECK (mac ~ '^([0-9A-F]{2}:){5}[0-9A-F]{2}$'),

    CONSTRAINT ck_network_interfaces_ip CHECK (ip ~ '^((25[0-5]|2[0-4][0-9]|1[0-9][0-9]|[1-9]?[0-9])\.){3}(25[0-5]|2[0-4][0-9]|1[0-9][0-9]|[1-9]?[0-9])$')
);