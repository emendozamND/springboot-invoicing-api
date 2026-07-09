# 🚀 Spring Boot Invoicing API

RESTful Invoice Management System built with Java 21, Spring Boot, Spring Data JPA, Hibernate, MySQL, Maven and ModelMapper.

---

## 📌 Project Overview

This project is a RESTful API developed as part of my Java Spring Boot learning journey.

The application allows users to manage products, invoices, and invoice details while automatically calculating invoice totals using business logic implemented in the service layer.

The project follows a layered architecture and applies Java and Spring Boot best practices.

---

## 🛠 Technologies

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- Maven
- MySQL
- ModelMapper
- Lombok
- REST API
- JSON
- Postman
- Git

---

## 📂 Project Architecture

```
Controller
    │
    ▼
Service
    │
    ▼
Repository
    │
    ▼
MySQL Database
```

---

## ✨ Features

- Product CRUD
- Invoice CRUD
- Invoice Detail Management
- Automatic Invoice Total Calculation
- RESTful Endpoints
- DTO Pattern
- Entity Mapping using ModelMapper
- Transaction Management
- Data Persistence with Spring Data JPA
- JSON Request / Response

---

## 📦 Project Structure

```
src
 ├── controller
 ├── dto
 ├── exception
 ├── model
 ├── repository
 ├── service
 ├── config
 └── resources
      ├── application.properties
      └── sql
```

---

## 🗄 Database

Database Engine:

- MySQL

Main Tables:

- Products
- Invoices
- InvoiceDetails

Relationships:

- Invoice → InvoiceDetails (OneToMany)
- Product → InvoiceDetails (ManyToOne)

---

## 🔥 REST Endpoints

### Products

- GET /api/v1/productos
- GET /api/v1/productos/{id}
- POST /api/v1/productos
- PUT /api/v1/productos
- DELETE /api/v1/productos/{id}

### Invoices

- GET /api/v1/facturas
- GET /api/v1/facturas/{id}
- POST /api/v1/facturas
- DELETE /api/v1/facturas/{id}

---

## ▶️ How to Run

Clone the repository

```bash
git clone https://github.com/yourusername/springboot-invoicing-api.git
```

Go to the project

```bash
cd springboot-invoicing-api
```

Configure your MySQL credentials in

```
application.properties
```

Run the application

```bash
mvn spring-boot:run
```

---

## 🧪 Testing

The API can be tested using:

- Postman
- IntelliJ HTTP Client
- cURL

---

## 📚 Concepts Applied

- Object-Oriented Programming (OOP)
- Dependency Injection
- Layered Architecture
- DTO Pattern
- Repository Pattern
- Service Layer Pattern
- Spring Boot
- Spring Data JPA
- Hibernate ORM
- REST API Design
- Transaction Management
- CRUD Operations

---

## 👨‍💻 Author

**Elías Mendoza**

Senior Full Stack Developer

GitHub:
https://github.com/emendozamND

LinkedIn:
https://www.linkedin.com/in/eliasmendozam/
