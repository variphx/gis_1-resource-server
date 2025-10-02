INSERT INTO currencies (name, created_at) VALUES
('VND', CURRENT_TIMESTAMP),
('USD', CURRENT_TIMESTAMP);

INSERT INTO products (name, created_at) VALUES
('DISWASHER_001', CURRENT_TIMESTAMP),
('WASHING_MACHINE_001', CURRENT_TIMESTAMP);

INSERT INTO product_prices (product_id, currency_id, price) VALUES
(1, 1, 30000.0),
(1, 2, 1.20),
(2, 1, 40000.0),
(2, 2, 2.0);