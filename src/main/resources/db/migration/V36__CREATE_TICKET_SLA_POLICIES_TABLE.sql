CREATE TABLE ticket_sla_policies (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    ticket_id UUID NOT NULL UNIQUE REFERENCES tickets(id) ON DELETE CASCADE,
    sla_start_at TIMESTAMP NOT NULL DEFAULT now(),
    sla_warn_at TIMESTAMP NOT NULL,
    due_at TIMESTAMP NOT NULL,
    resolved_at TIMESTAMP,
    cancelled_at TIMESTAMP
);