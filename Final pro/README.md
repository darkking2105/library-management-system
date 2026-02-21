# Library Management System — Final Project

**Spring Boot + AngularJS** — Full-stack library management with JWT auth, roles (Admin, Librarian, Student), Swagger, and MySQL.

---

## Contents of This Folder

| Document | Description |
|----------|-------------|
| **README.md** (this file) | Project overview and quick start |
| **DOCUMENTATION.md** | Full project documentation (architecture, features, tech stack) |
| **SETUP_AND_RUN.md** | Database setup, how to run backend and frontend, login credentials |
| **API_REFERENCE.md** | REST API summary and sample request/response |
| **CONCEPTS_REFERENCE.md** | Mapping of syllabus concepts to project files |
| **PROJECT_STRUCTURE.md** | Folder structure and what to exclude when packaging |

---

## Quick Start

1. **Database:** Create MySQL database `library_books`. Set `username`/`password` in `src/main/resources/application.yaml`.
2. **Backend:** Run `Application.java` or `.\mvnw.cmd spring-boot:run`. Server: **http://localhost:8084**
3. **Frontend:** `cd frontend` → `npx serve -l 3000` → open **http://localhost:3000**
4. **Login:** admin@library.com / admin123 (Admin) or librarian@library.com / lib123 (Librarian). Students: add via Students page, then login with email / student123.
5. **Swagger:** http://localhost:8084/swagger-ui.html

---

## Project Location

The **source code** lives in the **parent directory** of "Final pro":

- Backend: `../src/main/java/`, `../pom.xml`, `../src/main/resources/`
- Frontend: `../frontend/`

When packaging for delivery, **exclude**: `target/`, `.idea/`, `.git/` (see PROJECT_STRUCTURE.md).

---

## Features

- **Books & Students** — CRUD via REST API and Angular UI
- **Borrow / Return** — Borrow records; speculation (reference-only) books (Librarian)
- **JWT Authentication** — Login; roles: Admin, Librarian, Student
- **Admin dashboard** — Total books, total borrowed, borrower details
- **Librarian** — Mark books as “keep in library” (speculation)
- **Student** — My borrows (deadlines), new arrivals, library pass renewal date
- **Swagger** — OpenAPI docs at `/swagger-ui.html`
- **Logger** — SLF4J in services and auth

See **DOCUMENTATION.md** for full details.
