ALTER TABLE network_devices ADD COLUMN ip VARCHAR(15);
ALTER TABLE network_devices ADD COLUMN mac VARCHAR(17);

ALTER TABLE network_devices ADD CONSTRAINT ck_network_devices_ip CHECK (ip ~ '^((25[0-5]|2[0-4][0-9]|1[0-9][0-9]|[1-9]?[0-9])\.){3}(25[0-5]|2[0-4][0-9]|1[0-9][0-9]|[1-9]?[0-9])$');
ALTER TABLE network_devices ADD CONSTRAINT ck_network_devices_mac CHECK (mac ~ '^([0-9A-F]{2}:){5}[0-9A-F]{2}$');