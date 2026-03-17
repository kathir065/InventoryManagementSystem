CREATE DATABASE inventory_db;

USE inventory_db;

CREATE TABLE products (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    price DOUBLE,
    quantity INT
);

CREATE TABLE transactions (
    id INT PRIMARY KEY AUTO_INCREMENT,
    product_id INT,
    type VARCHAR(20),
    quantity INT,
    date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);