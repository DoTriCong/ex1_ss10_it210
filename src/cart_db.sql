CREATE DATABASE cart_db;

USE cart_db;

CREATE TABLE cart_item (
     id BIGINT PRIMARY KEY AUTO_INCREMENT,
     user_id VARCHAR(100),
     product_id VARCHAR(100),
     quantity INT
);

INSERT INTO cart_item(
    user_id,
    product_id,
    quantity
)
VALUES
    ('U01', 'P100', 2),
    ('U01', 'P200', 1),
    ('U02', 'P300', 5);