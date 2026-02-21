# API Reference

Base URL: **http://localhost:8084** (or your `server.port`).

---

## Auth (no token required)

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/auth/check | Backend health check |
| POST | /api/auth/seed | Create default admin & librarian (call once if needed) |
| POST | /api/auth/login | Login; body: `{ "email", "password" }` → returns `{ token, email, role, referenceId }` |

---

## Books

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/books | List all books |
| GET | /api/books/new-arrivals | Latest 10 books |
| POST | /api/books | Add book; body: `{ title, author, isbn, category?, price?, available? }` |

**Sample POST body:** `{ "title": "Clean Code", "author": "Robert C. Martin", "isbn": "9780132350884" }`

---

## Students

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/students | List all students |
| GET | /api/students/{id} | Get one student |
| POST | /api/students | Add student; body: `{ name, email, studentId?, department? }` |
| PUT | /api/students/{id} | Update student |
| DELETE | /api/students/{id} | Delete student |

**Sample POST body:** `{ "name": "John Doe", "email": "john@example.com", "studentId": "STU001", "department": "Computer Science" }`

---

## Borrows

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/borrows | List all borrow records |
| POST | /api/borrows | Borrow; body: `{ studentId, isbn }` |
| PUT | /api/borrows/{id}/return | Return book |

**Sample POST body:** `{ "studentId": 1, "isbn": "9780132350884" }`

---

## Admin (JWT, role ADMIN)

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/admin/dashboard | Total books, total borrowed, borrower details array |

---

## Librarian (JWT, role LIBRARIAN or ADMIN)

| Method | Endpoint | Description |
|--------|----------|-------------|
| PUT | /api/librarian/books/{id}/speculation | Set book reference-only; body: `{ "referenceOnly": true/false }` |

---

## Student (JWT, role STUDENT)

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/students/me/borrows | My borrows (with deadlines) |
| GET | /api/students/me/pass | Library pass renewal date |

---

## Swagger

- **Swagger UI:** http://localhost:8084/swagger-ui.html  
- **OpenAPI JSON:** http://localhost:8084/v3/api-docs  

Use **Try it out** in Swagger for sample requests. For protected endpoints, use **Authorize** and enter `Bearer <your_token>`.
