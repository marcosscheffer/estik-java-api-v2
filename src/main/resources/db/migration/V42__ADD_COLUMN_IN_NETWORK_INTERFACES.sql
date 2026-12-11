ALTER TABLE network_interfaces ADD COLUMN linked_device_id UUID UNIQUE REFERENCES network_devices(id) ON DELETE RESTRICT;

ALTER TABLE network_interfaces ADD CONSTRAINT chk_interface_computer_or_device CHECK (computer_id IS NULL OR linked_device_id IS NULL);