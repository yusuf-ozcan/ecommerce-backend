# 🛒 E-Commerce Backend API

A scalable and production-ready RESTful API built for a modern e-commerce platform.  
This project provides core e-commerce functionalities such as **Product Management, Cart Operations, and Order Processing**, following **Layered Architecture** and **SOLID principles**.

---

## 🛠️ Tech Stack & Tools

- **Core:** Java 17, Spring Boot 3.x  
- **Data:** Spring Data JPA, MySQL  
- **Security:** Spring Security & JWT *(In Progress)*  
- **API Documentation:** Swagger UI / OpenAPI 3.0  
- **Build Tool:** Maven  

---

## 📂 Project Structure

```
src/main/java/com/yusufozcan/ecommerce
 ├── controller/    # REST Endpoints
 ├── service/       # Business Logic
 ├── repository/    # Database Access (JPA)
 ├── model/         # Database Entities
 ├── dto/           # Data Transfer Objects
 └── config/        # Security & Swagger Configurations
```

---

## 🚀 Key Features

### ✅ Product Management
- Detailed product listing  
- Category-based filtering  
- Stock tracking  

### ✅ Data Integrity
- Secure encapsulation using DTOs  
- Clean separation between entity and API models  

### ✅ Scalability
- Pagination support  
- Dynamic sorting and filtering  

### ✅ Persistence Layer
- MySQL for reliable data storage  
- Efficient querying with Spring Data JPA  

---

## 📅 Roadmap & Progress

- [x] Project setup & MySQL integration  
- [x] Product & Category CRUD operations  
- [x] Pagination & Dynamic Search support  
- [ ] User Authentication (Spring Security + JWT)  
- [ ] Shopping Cart implementation  
- [ ] Order management & stock deduction  
- [ ] Unit Testing with JUnit & Mockito  

---

## ⚙️ Setup & Installation

### 1️⃣ Create Database
```sql
CREATE DATABASE ecommerce_db;
```

### 2️⃣ Configure Application Properties

Update your `application.properties` file with your MySQL credentials:

```properties
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 3️⃣ Build & Run the Project

```bash
mvn clean install
mvn spring-boot:run
```

---

## 📖 API Documentation

After running the application, access Swagger UI:

```
http://localhost:8080/swagger-ui.html
```

---

## 📌 Future Improvements

- Role-based authorization (Admin/User)
- Payment integration
- Docker support
- CI/CD pipeline integration
- Deployment to cloud (AWS / Azure / GCP)

---

## 👤 Author

**Yusuf Özcan**  
- GitHub: https://github.com/yusuf-ozcan  
- LinkedIn: https://www.linkedin.com/in/yusuf-oezcan/

---

