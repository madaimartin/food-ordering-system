# Food Ordering System

A Spring Boot based REST API application for a food ordering system.

The application provides functionality for customers to register, authenticate,
browse restaurants and menus, and place orders. Restaurants can manage incoming
orders and update their status.

---

## Technologies

- Java 21
- Spring Boot 4.1.0
- Spring Web MVC
- Spring Data JPA / Hibernate
- Spring Security
- Maven
- SQL Server
- JUnit

---

## Project Structure

The application follows a layered architecture:

- Controller layer - REST API endpoints
- Service layer - business logic
- Repository layer - database communication
- Entity layer - database models
- DTO layer - API request and response models

---

## Requirements

Before running the application, make sure the following are installed:

- Java 17+
- Maven
- SQL Server database

---

## Database Setup

The project contains SQL scripts for database initialization.

The scripts can be found in:


src/main/resources/


### schema.sql

Creates the required database tables:

- users
- restaurants
- menu_items
- orders
- order_items

### data.sql

Inserts initial fixed data:

- restaurants
- menu items

These records are used as initial application data.

---

## Configuration

Database and application settings can be configured in:


src/main/resources/application.properties


Example configuration:

```properties
spring.datasource.url=jdbc:sqlserver://localhost:1433;databaseName=foodorderingsystem
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=none
spring.sql.init.mode=always
```

Update the database credentials according to your local environment.

## Build the Application

Clone the repository:

git clone <repository-url>

Navigate to the project directory:

cd food-ordering-system

## Build the application:

mvn clean install
Run the Application

Start the application using Maven:

mvn spring-boot:run

The application will start on:

http://localhost:8080

## API Documentation (Swagger)

Swagger UI is available after starting the application:

http://localhost:8080/swagger-ui/index.html

## Available API documentation includes:

Authentication endpoints
Restaurant endpoints
Menu endpoints
Order endpoints
Authentication and Authorization

The application uses Spring Security with role-based authorization.

## Available roles:

ROLE_CUSTOMER
ROLE_RESTAURANT

Customers can:
- register
- login
- view restaurants
- view menus
- create orders

Restaurants can:
- view incoming orders
- update order status
- view order details
- Testing

The project contains unit tests for the application components.

Tests can be executed with:

mvn test

## Notes

The application uses Hibernate/JPA for persistence.
Database schema creation and initial data loading are handled through the provided SQL scripts.

## Future Improvements

The following features could be implemented as future improvements:

- **JWT-based authentication**
    - Replace the current authentication mechanism with stateless JWT token-based authentication.
    - Implement access and refresh tokens for improved security and session management.

- **Frontend application**
    - Develop a dedicated frontend application using modern frameworks such as **React** or **Angular**.
    - Provide a user interface for customers to browse restaurants, manage orders, and track order statuses.
    - Provide a restaurant dashboard for managing incoming orders.

- **Real-time order status updates**
    - Implement real-time communication using **WebSocket** technology.
    - Notify customers immediately when their order status changes (for example: received, preparing, ready, delivered).
