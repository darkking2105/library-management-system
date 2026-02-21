package com.LibraryManagement.SLM11.Controller;

// CONCEPT: REST API Development — POST, PUT, ResponseEntity
// CONCEPT: Dependency Injection (DI) / Inversion of Control (IOC) — constructor injection

import com.LibraryManagement.SLM11.model.BorrowRecord;
import com.LibraryManagement.SLM11.model.BorrowRequest;
import com.LibraryManagement.SLM11.service.BookService;
import com.LibraryManagement.SLM11.service.BorrowService;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/borrows")
public class BorrowController {

    private final BorrowService borrowService;
    private final BookService bookService;

    public BorrowController(BorrowService borrowService, BookService bookService) {
        this.borrowService = borrowService;
        this.bookService = bookService;
    }

    @GetMapping
    @Transactional(readOnly = true)
    public ResponseEntity<List<BorrowRecord>> getAllBorrows() {
        return ResponseEntity.ok(borrowService.getAllBorrows());
    }

    @PostMapping
    public ResponseEntity<BorrowRecord> borrowBook(@RequestBody BorrowRequest request) {
        BorrowRecord record = borrowService.borrow(
                request.getStudentId(), request.getIsbn(), bookService);
        return record != null
                ? ResponseEntity.status(201).body(record)
                : ResponseEntity.badRequest().build();
    }

    @PutMapping("/{id}/return")
    @Transactional
    public ResponseEntity<String> returnBook(@PathVariable Long id) {
        borrowService.returnBook(id);
        return ResponseEntity.ok("Book returned successfully");
    }
}

