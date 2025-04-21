CREATE TYPE status AS enum (
    'created',
    'confirmed',
    'in_work',
    'delivering',
    'done',
    'cancelled by client',
    'cancelled by point'
    );
CREATE TABLE IF NOT EXISTS addresses
(
    id    uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    value varchar(180) NOT NULL
);

CREATE TABLE IF NOT EXISTS points
(
    id         uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    title      varchar(100) NOT NULL,
    address_id uuid REFERENCES addresses (id),
    is_open    bool             DEFAULT TRUE
);


CREATE TABLE IF NOT EXISTS users
(
    id                   bigserial PRIMARY KEY,
    full_name            varchar(400)        NOT NULL,
    birth_date           date                NOT NULL,
    phone                varchar(11) UNIQUE  NOT NULL,
    social_network_links jsonb DEFAULT '{}',
    password             varchar(128)        NOT NULL,
    email                varchar(128) UNIQUE NOT NULL
);

CREATE INDEX IF NOT EXISTS idx_user_birth_date ON users (birth_date);
CREATE INDEX IF NOT EXISTS idx_user_phone ON users USING hash (phone);

CREATE TABLE IF NOT EXISTS orders
(
    id                       bigserial PRIMARY KEY,
    owner_id                 bigint REFERENCES users (id),
    status                   status    DEFAULT 'created',
    created_at               timestamp DEFAULT NOW(),
    updated_at               timestamp DEFAULT NOW(),
    cost                     numeric(10, 2) NOT NULL,
    address_from             uuid            NOT NULL REFERENCES points(id),
    address_to               uuid            NOT NULL REFERENCES addresses (id),
    planned_time_to_delivery timestamp
);

CREATE INDEX IF NOT EXISTS idx_orders_status ON orders (status);

CREATE TABLE IF NOT EXISTS items
(
    id       bigserial PRIMARY KEY,
    title    varchar(100) NOT NULL,
    metadata jsonb        NOT NULL
);

CREATE TABLE IF NOT EXISTS order_items
(
    order_id int REFERENCES orders (id),
    item_id  int REFERENCES items (id),
    price    numeric(10, 2) NOT NULL,
    PRIMARY KEY (order_id, item_id)
);

CREATE TABLE IF NOT EXISTS point_items
(
    id                 uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    point_id           uuid REFERENCES points (id),
    item_id            int REFERENCES items (id) NOT NULL,
    item_price         numeric(10, 2)            NOT NULL,
    available_amount   int              DEFAULT 0,
    available_on_point bool             DEFAULT TRUE
);

CREATE INDEX IF NOT EXISTS idx_points_address_id ON points (title);