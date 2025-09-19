# Product Management System

A Spring Boot **console application** for managing products, designed to help businesses organize, track, and maintain product information efficiently through a command-line interface.

## Features

- Add, update, delete, and view products via console
- Search and filter products by name or category
- Persistent storage using a database (H2 by default, supports PostgreSQL/MySQL)
- Simple, easy-to-use command-line interface

## Technologies Used

- Java 17+
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven

## Getting Started

### Prerequisites

- Java 17 or newer
- Maven or Gradle

### Setup

1. **Clone the repository**
    ```bash
    git clone https://github.com/harshalmandliya/product-management-system.git
    cd product-management-system
    ```

2. **Configure the database**
    - Default configuration uses H2 (in-memory).  
    - To use MySQL/PostgreSQL, update `src/main/resources/application.properties` with your database credentials.

3. **Build and run the application**
    ```bash
    mvn spring-boot:run
    ```
    Or, if using Gradle:
    ```bash
    ./gradlew bootRun
    ```

4. **Use the application**
    - Interact with the system through the console.
    - Example operations:
      - **Add Product** – Enter product details to save
      - **View Products** – List all products
      - **Update Product** – Modify an existing product by ID
      - **Delete Product** – Remove a product by ID
      - **Search Products** – Filter products by name or category

## Contributing

1. Fork the repository  
2. Create your feature branch (`git checkout -b feature/YourFeature`)  
3. Commit your changes (`git commit -am 'Add some feature'`)  
4. Push to the branch (`git push origin feature/YourFeature`)  
5. Create a Pull Request  
