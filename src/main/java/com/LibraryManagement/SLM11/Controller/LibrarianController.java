package com.LibraryManagement.SLM11.Controller;

// ================================================================
// CONCEPT: Role-Based Authorization — LIBRARIAN can keep speculation books in library
// CONCEPT: Logger Implementation — log when book is set as reference-only
// ================================================================

import com.LibraryManagement.SLM11.model.Book;
import com.LibraryManagement.SLM11.service.BookService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/librarian")
public class LibrarianController {

    private static final Logger logger = LoggerFactory.getLogger(LibrarianController.class);

    private final BookService bookService;

    public LibrarianController(BookService bookService) {
        this.bookService = bookService;
    }

    /** Set book as speculation/reference — stays in library, not for loan. */
    @PutMapping("/books/{id}/speculation")
    public ResponseEntity<Book> setSpeculation(@PathVariable Long id, @RequestBody SpeculationRequest request) {
        Book book = bookService.findById(id).orElse(null);
        if (book == null) return ResponseEntity.notFound().build();
        book.setReferenceOnly(request.isReferenceOnly());
        book = bookService.save(book);
        logger.info("Librarian set book id={} referenceOnly={}", id, request.isReferenceOnly());
        return ResponseEntity.ok(book);
    }

    public static class SpeculationRequest {
        private boolean referenceOnly;
        public boolean isReferenceOnly() { return referenceOnly; }
        public void setReferenceOnly(boolean referenceOnly) { this.referenceOnly = referenceOnly; }
    }
}
