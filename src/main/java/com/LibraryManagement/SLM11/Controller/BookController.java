package com.LibraryManagement.SLM11.Controller;

// ================================================================
// CONCEPT: MVC Architecture — this class = Controller; Service = Model layer; View = JSON
// CONCEPT: REST API Development — GET/POST, ResponseEntity, @RequestBody
// CONCEPT: Dependency Injection (DI) — BookService injected via constructor (IoC)
// ================================================================

import com.LibraryManagement.SLM11.model.Book;
import com.LibraryManagement.SLM11.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    /** New arrivals — for student dashboard (public). */
    @GetMapping("/new-arrivals")
    public ResponseEntity<List<Book>> getNewArrivals() {
        return ResponseEntity.ok(bookService.getNewArrivals());
    }

    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        return ResponseEntity.status(201).body(bookService.save(book));
    }
}
