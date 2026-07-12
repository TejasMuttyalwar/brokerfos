CREATE TABLE properties (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    firm_id UUID,
    owner_client_id UUID,

    title VARCHAR(255) NOT NULL,

    property_type VARCHAR(30) NOT NULL,
    property_purpose VARCHAR(20) NOT NULL,
    property_status VARCHAR(30) NOT NULL,

    address VARCHAR(255) NOT NULL,
    city VARCHAR(100) NOT NULL,
    state VARCHAR(100) NOT NULL,
    postal_code VARCHAR(20),
    country VARCHAR(100) NOT NULL,

    expected_price NUMERIC(15,2),
    expected_rent NUMERIC(15,2),
    maintenance NUMERIC(15,2),

    area NUMERIC(10,2),
    area_unit VARCHAR(20),

    bedrooms INTEGER,
    bathrooms INTEGER,
    parking INTEGER,

    floor INTEGER,
    total_floors INTEGER,

    property_age INTEGER,

    negotiable BOOLEAN DEFAULT FALSE,

    description TEXT,

    active BOOLEAN DEFAULT TRUE,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);