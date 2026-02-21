# Concept Reference — Where Each Heading Is Used

This document maps the syllabus headings to files and sections in this project.

---

## Core Java Concepts

| Heading | Where Used |
|--------|------------|
| **Data Types** | `model/Book.java` — primitives, reference type (String) |
| **Arrays** | `model/Book.java` — `String[] genres` |
| **Strings** | `model/Book.java` — String fields, `getFormattedTitle()`, `isValidISBN()` |
| **OOPS: Encapsulation** | `model/LibraryUser.java` — private fields, public getters/setters with validation |
| **OOPS: Inheritance** | `model/Student.java`, `model/Librarian.java` — extend `LibraryUser` |
| **OOPS: Polymorphism** | `model/LibraryUser.java` — abstract methods; overrides in Student/Librarian |
| **Collections (List, Map, Set, Queue)** | `service/BorrowService.java` — ArrayList, HashMap, HashSet, LinkedList (Queue) |
| **Exception Handling** | `service/BookService.java`; `exception/BookNotFoundException.java`, `GlobalExceptionHandler.java` |
| **Functional Programming** | `service/BookService.java` — lambdas, method references, `Predicate<Book>` |
| **Optional** | `service/BookService.java` — `Optional<Book>`, `orElseThrow()` |
| **Stream APIs** | `service/BookService.java` — `stream()`, `filter()`, `map()`, `sorted()`, `collect()` |

---

## Advanced Java & Backend

| Heading | Where Used |
|--------|------------|
| **MVC Architecture** | Controller/*, service/*, JSON view |
| **REST API Development** | All Controller classes — @GetMapping, @PostMapping, etc. |
| **API Integration** | Frontend (AngularJS) calls /api/** |
| **Dependency Injection (DI)** | Constructor injection in controllers and services |
| **Inversion of Control (IOC)** | Spring Boot Application.java; Spring container |
| **Logger Implementation** | BookService, BorrowService, AuthService, AdminController, JwtUtil, etc. |
| **JUnit Testing** | `service/BookServiceTest.java` — @Test, @Mock, @InjectMocks |

---

## Spring Boot & Microservices

| Heading | Where Used |
|--------|------------|
| **Spring Boot Configuration** | `application.yaml` — server, datasource, jpa, eureka, jwt, logging |
| **Microservices Architecture** | `application.yaml` — eureka client, service name, port |
| **Service Layer Design** | `service/BookService.java`, `BorrowService.java`, `AuthService.java`, etc. |
| **Eureka Service Discovery** | `application.yaml` — eureka.client.service-url.defaultZone |
| **JWT Authentication** | `security/JwtUtil.java`, `AuthController.java`, `application.yaml` |
| **Role-Based Authentication & Authorization** | `SecurityConfig.java`; Admin, Librarian, StudentMe controllers |
| **Swagger for API Documentation** | `config/SwaggerConfig.java`; springdoc in pom.xml |

---

## Database & ORM

| Heading | Where Used |
|--------|------------|
| **MySQL** | `application.yaml` — datasource.url |
| **Hibernate ORM** | `application.yaml` — jpa.hibernate.ddl-auto; all @Entity classes |
| **Entity Mapping & Configuration** | `model/BorrowRecord.java`, `Book.java`, `Student.java` — @Entity, @Table, @ManyToOne, @Column, @PrePersist |

---

## Frontend Development

| Heading | Where Used |
|--------|------------|
| **AngularJS** | `frontend/index.html`, `frontend/js/app.js`, `frontend/views/*.html` |
| **Two-Way Data Binding** | `ng-model` in views; controllers |
| **Routing** | `frontend/js/app.js` — ngRoute, `$routeProvider.when()`, `ng-view` |

---

## Quick File Index

- **Data Types, Arrays, Strings:** `model/Book.java`
- **Encapsulation, Inheritance, Polymorphism:** `model/LibraryUser.java`, `Student.java`, `Librarian.java`
- **Collections:** `service/BorrowService.java`
- **Exception Handling:** `exception/*.java`, `service/BookService.java`
- **Optional, Stream, Functional:** `service/BookService.java`
- **MVC, REST, DI, IOC:** `Controller/*.java`, `service/*.java`, `Application.java`
- **Logger:** Multiple services and controllers
- **JUnit:** `service/BookServiceTest.java`
- **JWT, Role-Based Auth:** `security/JwtUtil.java`, `AuthController.java`, `SecurityConfig.java`
- **Swagger:** `config/SwaggerConfig.java`
- **MySQL, Hibernate, Entity Mapping:** `application.yaml`, `model/BorrowRecord.java`, `Book.java`
- **AngularJS, Two-Way Binding, Routing:** `frontend/`
