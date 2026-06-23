# Inventory Management System

A JavaFX-based inventory management application with MySQL database integration. Supports multiple user roles (Admin, Client) for managing products, suppliers, and inventory operations.

## Features

- **Admin Dashboard**: Product management, supplier management, inventory tracking
- **Client Dashboard**: Browse products, manage cart, view orders
- **User Authentication**: Role-based login (Admin/Client)
- **Product Management**: Add, edit, delete products with discount and pricing
- **Supplier Management**: Track suppliers and product categories
- **Cart System**: Add items to cart with discount calculation
- **Statistics**: View inventory reports and analytics

## Demo Screenshots

![Intro](screenshots/Intro.png)

### Login & Authentication

![Sign Up Page](screenshots/Sign%20Up%20Page.png)
![Login Page](screenshots/Login%20Page.png)
![Login As Admin](screenshots/Login%20As%20Admin.png)

### Admin Dashboard

![Home Page Admin](screenshots/Home%20Page%20Admin.png)
![Product Management](screenshots/Product.png)
![Add Supplier](screenshots/Add%20Supplier.png)
![Supplier Added Successfully](screenshots/Supplier%20Added%20Successfully.png)
![Suppliers](screenshots/Suppliers.png)
![Reports](screenshots/Reports.png)

### Client Interface

![Client View](screenshots/Client.png)
![Client Home Page](screenshots/Client%20Home%20Page.png)
![Shopping Cart Empty](screenshots/Cart%20Empty.png)
![Client Selection](screenshots/Client%20Selection.png)
![Shopping Cart Full](screenshots/Cart%20Full.png)
![Invoice](screenshots/Invoice.png)

## Prerequisites

### System Requirements

- **Java**: JDK 19.0.1 or higher
- **JavaFX**: 19.0.2 (included via Maven local repository)
- **MySQL**: 8.0 (via Docker or local installation)
- **Docker** (optional, for database via container)

### Software Installation

1. **Java Development Kit (JDK 19)**
    - Download from [Oracle JDK](https://www.oracle.com/java/technologies/downloads/)
    - Install and verify: `java -version`

2. **Docker Desktop** (recommended for easy database setup)
    - Download from [Docker](https://www.docker.com/products/docker-desktop)
    - Install and verify: `docker --version`
