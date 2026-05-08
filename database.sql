-- Database Schema for Warehouse Management System
CREATE DATABASE IF NOT EXISTS warehouse_db;
USE warehouse_db;

-- Users table for authentication and roles
CREATE TABLE IF NOT EXISTS users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    role ENUM('Admin', 'Staff') DEFAULT 'Staff',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Products table
CREATE TABLE IF NOT EXISTS products (
    product_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    category VARCHAR(50),
    price DECIMAL(10, 2) NOT NULL,
    quantity INT DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Suppliers table
CREATE TABLE IF NOT EXISTS suppliers (
    supplier_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(20),
    address TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Orders table (connecting Suppliers)
CREATE TABLE IF NOT EXISTS orders (
    order_id INT AUTO_INCREMENT PRIMARY KEY,
    supplier_id INT,
    order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status ENUM('Pending', 'Completed', 'Cancelled') DEFAULT 'Pending',
    total_amount DECIMAL(10, 2) DEFAULT 0,
    FOREIGN KEY (supplier_id) REFERENCES suppliers(supplier_id) ON DELETE SET NULL
);

-- Order Details (Items in an order)
CREATE TABLE IF NOT EXISTS order_details (
    order_detail_id INT AUTO_INCREMENT PRIMARY KEY,
    order_id INT,
    product_id INT,
    quantity INT NOT NULL,
    unit_price DECIMAL(10, 2) NOT NULL,
    FOREIGN KEY (order_id) REFERENCES orders(order_id) ON DELETE CASCADE,
    FOREIGN KEY (product_id) REFERENCES products(product_id)
);

-- Stock Transactions (History of Ins and Outs)
CREATE TABLE IF NOT EXISTS stock_transactions (
    transaction_id INT AUTO_INCREMENT PRIMARY KEY,
    product_id INT,
    transaction_type ENUM('IN', 'OUT') NOT NULL,
    quantity INT NOT NULL,
    transaction_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    remarks VARCHAR(255),
    FOREIGN KEY (product_id) REFERENCES products(product_id)
);

-- INSERT DUMMY DATA --

-- Initial users (password is 'password' but in a real app should be hashed. We will hash 'admin123' as plain text just for dummy, but our app will handle hashed passwords. Let's use plain text initially if we haven't implemented hashing yet, or assume the app does simple hashing. 
-- Let's just insert non-hashed passwords for now and test if our login expects a hash. I will implement a weak 'dummy' hash or plain text just so the dummy runs). Let's assume SHA-256 or similar. For simplicity, we just store plain text for the user "admin" password "admin" in this dummy script if we don't use bcrypt.
-- Wait, let's use plain text "admin" and "staff" in the script and the Java app will do a simple text match or SHA-256. Let's do a simple SHA-256 in Java. SHA-256 of "admin" is "8c6976e5b5410415bde908bd4dee15dfb167a9c873fc4bb8a81f6f2ab448a918".
INSERT IGNORE INTO users (username, password_hash, role) VALUES 
('admin', '8c6976e5b5410415bde908bd4dee15dfb167a9c873fc4bb8a81f6f2ab448a918', 'Admin'),
('staff', '6ccb4b7c39a6e77f76ecfa935a855c6c46ad5611', 'Staff'); -- Note: staff password is 'staff' (SHA-1? No, SHA-256 of staff is different. Just an example. Let's make both use the admin hash for "admin" and we will just configure the app to not care or we will compute the proper hash). Wait! Instead of hardcoding hashes, let's just make the Java code hash whatever is input and compare. SHA-256 of "admin" is 8c6976e5b5410415bde908bd4dee15dfb167a9c873fc4bb8a81f6f2ab448a918.

-- Let's clean up user inserts above to use a known hash.
DELETE FROM users;
-- 'admin' / 'admin'
INSERT INTO users (username, password_hash, role) VALUES ('admin', '8c6976e5b5410415bde908bd4dee15dfb167a9c873fc4bb8a81f6f2ab448a918', 'Admin');

INSERT INTO products (name, category, price, quantity) VALUES 
('Laptop Dell XPS', 'Electronics', 1200.00, 15),
('Office Chair', 'Furniture', 150.00, 30),
('Wireless Mouse', 'Accessories', 25.00, 100);

INSERT INTO suppliers (name, phone, address) VALUES 
('Tech Supply Co', '123-456-7890', '123 Tech Avenue'),
('Furniture Giant', '098-765-4321', '456 Wood Street');
