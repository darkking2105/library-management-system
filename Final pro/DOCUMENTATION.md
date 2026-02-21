# Library Management System — Full Documentation

## 1. Overview

Full-stack **Library Management** application:

- **Backend:** Spring Boot 4, Spring Security, JWT, Spring Data JPA, MySQL, Swagger (OpenAPI 3).
- **Frontend:** AngularJS (1.8), separate `frontend/` folder; routing, two-way binding, role-based views.

---

## 2. Architecture

- **MVC:** Controllers handle HTTP; Services hold business logic; JSON is the view for API.
- **Layers:** Controller → Service → Repository (JPA) → MySQL.
- **Security:** JWT in `Authorization: Bearer <token>`; roles ADMIN, LIBRARIAN, STUDENT.
- **Frontend–Backend:** CORS allows `http://localhost:3000` (or same-origin); frontend calls `http://localhost:8084/api/**`.

---

## 3. Technology Stack

| Layer | Technology |
|-------|------------|
| Backend | Java 17+, Spring Boot 4, Spring Web MVC, Spring Security, Spring Data JPA |
| Auth | JWT (jjwt), BCrypt |
| Database | MySQL, Hibernate ORM |
| API docs | Swagger / springdoc-openapi 3.x |
| Frontend | AngularJS 1.8, ngRoute, static HTML/JS/CSS |
| Build | Maven |

---

## 4. Main Features

- **Books:** List, add (title, author, ISBN, category, price); optional “reference only” (speculation) for librarians.
- **Students:** List, add (name, email, student ID, department), delete; auto-created login (email / student123).
- **Borrow / Return:** Borrow by student + book (ISBN); list borrows; return by borrow ID. Reference-only books cannot be borrowed.
- **Auth:** Login (email + password) → JWT; role-based access to Admin, Librarian, Student endpoints.
- **Admin:** Dashboard with total books, total borrow records, and borrower details table.
- **Librarian:** Toggle books as “speculation” (keep in library).
- **Student:** My borrows (with deadlines), library pass renewal date, new arrivals.
- **Logging:** SLF4J in AuthService, BookService, BorrowService, AdminController, etc.
- **Swagger:** OpenAPI at `/v3/api-docs`, UI at `/swagger-ui.html`.

---

## 5. Project Structure (Summary)

```
(SLM1.1 project root)
├── src/main/java/com/LibraryManagement/SLM11/
│   ├── Application.java
│   ├── Controller/     (Book, Student, Borrow, Auth, Admin, Librarian, StudentMe)
│   ├── service/         (Book, Student, Borrow, Auth)
│   ├── repository/     (JPA: Book, Student, Borrow, AppUser)
│   ├── model/           (Book, Student, Librarian, LibraryUser, BorrowRecord, AppUser, DTOs)
│   ├── config/          (Security, WebConfig CORS, Swagger, DataLoader)
│   ├── security/        (JwtUtil, JwtAuthFilter)
│   ├── exception/       (BookNotFoundException, LibraryException, GlobalExceptionHandler)
│   └── dto/             (AuthRequest, AuthResponse, AdminDashboard, BorrowerDetail)
├── src/main/resources/
│   ├── application.yaml
│   └── static/          (optional copy of frontend for same-origin serve)
├── frontend/            (AngularJS app)
│   ├── index.html, js/app.js, css/style.css
│   └── views/           (home, books, students, borrows, login, admin-dashboard, etc.)
├── pom.xml
├── mvnw, mvnw.cmd
└── Final pro/           (this documentation set)
```

---

## 6. Configuration

- **Port:** `server.port: 8084` (application.yaml).
- **Database:** `spring.datasource.url: jdbc:mysql://localhost:3306/library_books`; set `username` and `password`.
- **JWT:** `jwt.secret` (min 32 chars), `jwt.expiration` (e.g. 86400000 ms).
- **CORS:** `WebConfig.java` allows `http://localhost:*` and `http://127.0.0.1:*` for `/api/**`.

---

## 7. Default Users (Created on First Run or via /api/auth/seed)

- **Admin:** admin@library.com / admin123  
- **Librarian:** librarian@library.com / lib123  
- **Student:** Add a student with email in the UI; login with that email / student123  

If login fails, call **POST /api/auth/seed** once to create default admin and librarian.

---

## 8. API Overview

- **Public:** GET /api/books, GET /api/books/new-arrivals, POST /api/auth/login, GET /api/auth/check, POST /api/auth/seed.
- **Authenticated (any):** POST/GET /api/books, /api/students, /api/borrows (current setup permits these).
- **Admin:** GET /api/admin/dashboard.
- **Librarian:** PUT /api/librarian/books/{id}/speculation.
- **Student:** GET /api/students/me/borrows, GET /api/students/me/pass.

See **API_REFERENCE.md** for request/response samples.

---

## 9. Concept Mapping

Syllabus concepts (Data Types, OOP, Collections, Exception Handling, Optional, Streams, MVC, REST, DI, Logger, JUnit, Spring Boot, Microservices, Eureka, JWT, Swagger, MySQL, Hibernate, AngularJS, Routing, Two-Way Binding) are implemented and mapped to files in **CONCEPTS_REFERENCE.md**.
