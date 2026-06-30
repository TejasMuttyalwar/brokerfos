CREATE TABLE clients (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    firm_id UUID,

    client_type VARCHAR(30) NOT NULL,

    first_name VARCHAR(100),
    last_name VARCHAR(100),
    company_name VARCHAR(255),

    email VARCHAR(255),
    phone VARCHAR(20) NOT NULL,
    alternate_phone VARCHAR(20),

    address TEXT,
    city VARCHAR(100),
    state VARCHAR(100),
    country VARCHAR(100),

    notes TEXT,

    is_active BOOLEAN NOT NULL DEFAULT TRUE,

    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);