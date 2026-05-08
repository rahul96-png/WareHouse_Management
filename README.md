# Warehouse Management System

A professional desktop application built using Java Swing (FlatLaf) and MySQL following the MVC architecture.

## Features
- **Modern UI**: Uses FlatLaf for a seamless, beautiful look and feel with hover effects and rounded buttons.
- **Dashboard**: See an overview of total products, low stock, suppliers, and pending orders.
- **Product Management**: Add, update, delete, and search products. Export data to CSV.
- **Supplier & Order Management**: Keep track of vendors and create Purchase Orders.
- **Stock Movement**: Record stock 'IN' and 'OUT' to accurately track inventory.

## Setup Instructions

### 1. Database Setup
1. You must have **MySQL Server** installed and running on `localhost:3306`.
2. Open your MySQL client (e.g., MySQL Workbench or CLI).
3. Open the `database.sql` file provided in the root folder and execute the entire script. This will create the `warehouse_db` database, tables, and insert dummy data.
4. The default connection in the code expects `root` as both username and password. If your MySQL root user has a different password, edit the `src/main/java/com/warehouse/util/DatabaseConnection.java` file and update the `PASSWORD` constant string.

### 2. Running the Application

**Option A: Using Maven (Recommended)**
If you have Maven installed on your machine:
1. Open a terminal in this directory (`c:\warehouse management`).
2. Run `mvn clean compile` to build the app and download dependencies.
3. Run `mvn exec:java -Dexec.mainClass="com.warehouse.main.WarehouseApp"`

**Option B: Using an IDE (Eclipse / IntelliJ IDEA)**
1. Import the folder as a "Maven Project" in your IDE. The IDE will automatically read the `pom.xml` and download the required libraries (MySQL Connector and FlatLaf).
2. Locate `WarehouseApp.java` under `com.warehouse.main`.
3. Right-click and choose **Run As -> Java Application**.

### 3. Login
- **Username**: `admin`
- **Password**: `admin`
*(Note: A simple SHA-256 hash was applied in the dummy SQL script for the 'admin' password)*
