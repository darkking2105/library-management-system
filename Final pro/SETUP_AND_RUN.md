# Setup and Run

## 1. Database (MySQL)

- Create database: `CREATE DATABASE library_books;`
- Tables are created automatically by Hibernate (`ddl-auto: update`).
- Set credentials in **`src/main/resources/application.yaml`**:
  - `spring.datasource.username`
  - `spring.datasource.password`

## 2. Run Backend

- **IDE:** Run `Application.java` (under `src/main/java/com/LibraryManagement/SLM11/`).
- **CLI:** In project root (where `pom.xml` is):  
  `.\mvnw.cmd spring-boot:run` (Windows) or `./mvnw spring-boot:run` (Mac/Linux).
- Server: **http://localhost:8084**

## 3. Run Frontend

- Open a terminal, go to **`frontend`** folder: `cd frontend`
- Run: `npx serve -l 3000`
- Open: **http://localhost:3000**

If the backend port is not 8084, set `var API_BASE = 'http://localhost:YOUR_PORT';` in **`frontend/js/app.js`**.

## 4. Login and Roles

- **Admin:** admin@library.com / admin123 → Admin dashboard (book count, borrow count, borrower details).
- **Librarian:** librarian@library.com / lib123 → Speculation (mark books as “keep in library”).
- **Student:** Add a student with email in the UI; login with that email / **student123** → My books (deadlines, pass renewal, new arrivals).

If users are missing, call **POST http://localhost:8084/api/auth/seed** once (or use “Create default users” on the login page).

## 5. Swagger

- **Swagger UI:** http://localhost:8084/swagger-ui.html  
- **OpenAPI JSON:** http://localhost:8084/v3/api-docs  

## 6. Checklist

- [ ] MySQL running; database `library_books` created
- [ ] `application.yaml` has correct DB username/password
- [ ] Backend started (port 8084)
- [ ] Frontend started (e.g. port 3000)
- [ ] Login works; Swagger loads
