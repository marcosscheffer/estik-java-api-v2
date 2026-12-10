INSERT INTO permissions ("role_id", "permission")
    SELECT r.id, unnest(ARRAY['NETWORK_READ', 'NETWORK_MANAGE'])
    FROM roles r WHERE r.name = 'SUPER'
    ON CONFLICT (role_id, permission) DO NOTHING;