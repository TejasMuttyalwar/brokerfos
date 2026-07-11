CREATE TABLE firms (
    id UUID PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    legal_name VARCHAR(200),
    email VARCHAR(150),
    phone VARCHAR(20),
    address VARCHAR(500),
    city VARCHAR(100),
    state VARCHAR(100),
    country VARCHAR(100) NOT NULL DEFAULT 'India',
    tax_identifier VARCHAR(50),

    owner_user_id UUID NOT NULL,

    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_firms_owner
        FOREIGN KEY (owner_user_id)
        REFERENCES users(id)
        ON DELETE RESTRICT,

    CONSTRAINT uk_firms_owner
        UNIQUE (owner_user_id)
);

CREATE TABLE firm_users (
    id UUID PRIMARY KEY,
    firm_id UUID NOT NULL,
    user_id UUID NOT NULL,

    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    joined_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_firm_users_firm
        FOREIGN KEY (firm_id)
        REFERENCES firms(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_firm_users_user
        FOREIGN KEY (user_id)
        REFERENCES users(id)
        ON DELETE RESTRICT,

    CONSTRAINT uk_firm_users_firm_user
        UNIQUE (firm_id, user_id),

    CONSTRAINT uk_firm_users_user
        UNIQUE (user_id)
);

CREATE INDEX idx_firm_users_firm_id
    ON firm_users(firm_id);

CREATE INDEX idx_firm_users_user_id
    ON firm_users(user_id);

CREATE INDEX idx_firms_is_active
    ON firms(is_active);