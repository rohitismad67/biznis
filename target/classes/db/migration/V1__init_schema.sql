CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    full_name VARCHAR(255) NOT NULL,
    phone_number VARCHAR(20) NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL,
    is_verified BOOLEAN DEFAULT FALSE,
    deleted_at TIMESTAMP WITH TIME ZONE,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE UNIQUE INDEX idx_user_phone_not_deleted ON users(phone_number) WHERE deleted_at IS NULL;

CREATE TABLE product (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    category_id BIGINT NOT NULL,
    unit VARCHAR(50) NOT NULL,
    deleted_at TIMESTAMP WITH TIME ZONE
);

CREATE TABLE rfq (
    id BIGSERIAL PRIMARY KEY,
    creator_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    trade_type VARCHAR(50) NOT NULL,
    quantity DECIMAL(19, 4) NOT NULL,
    target_price DECIMAL(19, 4) NOT NULL,
    location_city VARCHAR(255) NOT NULL,
    status VARCHAR(50) NOT NULL,
    deleted_at TIMESTAMP WITH TIME ZONE,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_rfq_creator FOREIGN KEY (creator_id) REFERENCES users(id),
    CONSTRAINT fk_rfq_product FOREIGN KEY (product_id) REFERENCES product(id)
);

CREATE TABLE otp_verification (
    id BIGSERIAL PRIMARY KEY,
    phone_number VARCHAR(20) NOT NULL,
    otp_code VARCHAR(10) NOT NULL,
    expiry_at TIMESTAMP WITH TIME ZONE NOT NULL,
    is_used BOOLEAN DEFAULT FALSE
);

CREATE TABLE lead_access_log (
    id BIGSERIAL PRIMARY KEY,
    viewer_id BIGINT NOT NULL,
    rfq_id BIGINT NOT NULL,
    viewed_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_log_viewer FOREIGN KEY (viewer_id) REFERENCES users(id),
    CONSTRAINT fk_log_rfq FOREIGN KEY (rfq_id) REFERENCES rfq(id)
);
