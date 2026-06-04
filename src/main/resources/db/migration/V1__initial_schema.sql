CREATE TABLE menu_items (
    id          VARCHAR(36)  PRIMARY KEY,
    name        VARCHAR(255) NOT NULL,
    description TEXT,
    price_cents BIGINT       NOT NULL,
    category    VARCHAR(100) NOT NULL,
    available   BOOLEAN      NOT NULL DEFAULT TRUE
);

CREATE TABLE carts (
    id       VARCHAR(36) PRIMARY KEY,
    guest_id VARCHAR(36) NOT NULL,
    UNIQUE (guest_id)
);

CREATE TABLE cart_items (
    id             VARCHAR(36)  PRIMARY KEY,
    cart_id        VARCHAR(36)  NOT NULL REFERENCES carts(id) ON DELETE CASCADE,
    menu_item_id   VARCHAR(36)  NOT NULL REFERENCES menu_items(id),
    menu_item_name VARCHAR(255) NOT NULL,
    quantity       INT          NOT NULL CHECK (quantity > 0),
    price_cents    BIGINT       NOT NULL,
    UNIQUE (cart_id, menu_item_id)
);

CREATE TABLE orders (
    id         VARCHAR(36)  PRIMARY KEY,
    guest_id   VARCHAR(36)  NOT NULL,
    status     VARCHAR(50)  NOT NULL,
    created_at TIMESTAMPTZ  NOT NULL
);

CREATE INDEX idx_orders_guest_id ON orders(guest_id);

CREATE TABLE order_items (
    id             VARCHAR(36)  PRIMARY KEY,
    order_id       VARCHAR(36)  NOT NULL REFERENCES orders(id) ON DELETE CASCADE,
    menu_item_id   VARCHAR(36)  NOT NULL,
    menu_item_name VARCHAR(255) NOT NULL,
    quantity       INT          NOT NULL CHECK (quantity > 0),
    price_cents    BIGINT       NOT NULL
);
