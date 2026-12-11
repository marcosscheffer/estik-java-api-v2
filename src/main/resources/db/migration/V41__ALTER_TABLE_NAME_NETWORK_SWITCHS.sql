ALTER TABLE network_switchs RENAME TO network_devices;

ALTER TABLE network_switch_ports RENAME TO network_device_ports;

ALTER TABLE network_device_ports RENAME COLUMN network_switch_id TO network_device_id;

ALTER TABLE network_interfaces RENAME COLUMN network_switch_port_id TO network_device_port_id;