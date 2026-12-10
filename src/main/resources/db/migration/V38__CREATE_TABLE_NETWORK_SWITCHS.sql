CREATE TABLE network_switchs (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(100) NOT NULL,
    quantity_ports INT NOT NULL,
    facility_id UUID NOT NULL REFERENCES facilities(id) ON DELETE RESTRICT,
    created_at TIMESTAMP NOT NULL DEFAULT now()
);

CREATE TABLE network_switch_ports (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    network_switch_id UUID NOT NULL REFERENCES network_switchs(id) ON DELETE CASCADE,
    port INT NOT NULL,

    CONSTRAINT uk_network_switch_id_port UNIQUE(network_switch_id, port)
);