# Item API (Java 8)

A simple, production‑style **Spring Boot REST API** for managing items (e‑commerce style) with **In-Memory-Database H2-DATABSE**, **Global Exception Handling**, and **Swagger (OpenAPI)**.

---

## 🔧 Tech Stack

* **Java**: 1.8
* **Framework**: Spring Boot 2.7.0
* **Database**: H2 (In-Memory)
* **ORM**: Spring Data JPA (Hibernate)
* **API Docs**: Swagger (OpenAPI)
* **Build Tool**: Maven
* **Hosting**: Render

---

## 📂 Project Structure

```
Item-API
 ├── controller        # REST Controllers               
 ├── model             # JPA Entities
 ├── repository        # Spring Data JPA repositories
 ├── service           # Business logic
 ├── exception         # Global exception handling
 └── config             # Swagger configuration
```

---

## ▶️ How to Run the Application (Local)

### Prerequisites

* Java **1.8** installed
* Maven installed
* MySQL running locally

### Steps

1. **Create Database**

````sql
H2 database is used in **in-memory mode**, so no manual database creation is required.

2. **Update `application.properties`**
```properties
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=sa

spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
````

3. **Build & Run**

```bash
mvn clean package
java -jar target/item-api-0.0.1-SNAPSHOT.jar
```

```

4. Application will start at:
```

[http://localhost:8080](http://localhost:8080)

````

---

## 🌐 API Endpoints

### ➕ Add Item
**POST** `/api/items`

**Request Body**
```json
{
  "name": "iPhone 15",
  "description": "Latest Apple iPhone",
  "price": 79999
}
````

**Response**

```json
{
  "id": 1,
  "name": "iPhone 15",
  "description": "Latest Apple iPhone",
  "price": 79999
}
```

---

### 🔍 Get Item by ID

**GET** `/api/items/{id}`

**Response (200 OK)**

```json
{
  "id": 1,
  "name": "iPhone 15",
  "description": "Latest Apple iPhone",
  "price": 79999
}
```

**Response (404 Not Found)**

```json
{
  "error": "Item not found with id: 1",
  "status": 404
}
```

---

## 🛡️ Input Validation

* Mandatory fields are validated using `javax.validation`
* Invalid input returns **400 Bad Request** with clear error messages

Example:

```json
{
  "name": "Item name is required",
  "price": "Price is required"
}
```

---

## ⚠️ Global Exception Handling

* Centralized error handling using `@RestControllerAdvice`
* Handles:

  * Resource Not Found (404)
  * Validation Errors (400)
  * Generic Server Errors (500)

This ensures clean and consistent API responses.

---

## 📘 Swagger (API Documentation)

Swagger UI is enabled for easy API testing and documentation.

### Access Swagger UI

```
http://localhost:8080/swagger-ui/index.html
```

---

## ☁️ Deployment (Render)

The application is deployed on **Render** using an **embedded H2 in-memory database**.

⚠️ Note: Since H2 is in-memory, data will be **reset on every application restart**. This is acceptable and even preferred for **sample tasks, demos, and evaluations**.

### Live URLs

* **Base URL**: [https://localhost:8080/api/items.com]
* **Swagger UI**: [https://localhot:8080/swagger-ui.html]

---

## 🗄️ Why H2 Database?

H2 is used instead of MySQL for this assignment because:

* No external database setup required
* Faster startup and testing
* Ideal for demos, POCs, and evaluation tasks
* Fully compatible with JPA and Hibernate

The application can be easily switched to MySQL or PostgreSQL by changing configuration only.

---

## 📌 Important Implementation Details

* Uses **Spring Data JPA Repository Pattern**
* MySQL persistence with auto table creation
* Environment‑based DB configuration for production
* Clean layered architecture (Controller → Service → Repository)

---

## 👤 Author

**Rajkumari Gavande**

---

## ✅ Conclusion

This project demonstrates a clean, scalable **Java 8 Spring Boot REST API** with real database integration, proper architecture, and production‑ready deployment.
