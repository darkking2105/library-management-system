package com.LibraryManagement.SLM11.Controller;

// ================================================================
// CONCEPT: Role-Based Authentication & Authorization — ADMIN only
// CONCEPT: Logger Implementation — SLF4J for admin dashboard access
// ================================================================

import com.LibraryManagement.SLM11.dto.AdminDashboardDto;
import com.LibraryManagement.SLM11.dto.BorrowerDetailDto;
import com.LibraryManagement.SLM11.model.BorrowRecord;
import com.LibraryManagement.SLM11.service.BookService;
import com.LibraryManagement.SLM11.service.BorrowService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private static final Logger logger = LoggerFactory.getLogger(AdminController.class);

    private final BookService bookService;
    private final BorrowService borrowService;

    public AdminController(BookService bookService, BorrowService borrowService) {
        this.bookService = bookService;
        this.borrowService = borrowService;
    }

    /** Admin dashboard: count of books, total borrowed, and borrower details. */
    @GetMapping("/dashboard")
    @Transactional(readOnly = true)
    public ResponseEntity<AdminDashboardDto> getDashboard() {
        logger.info("Admin dashboard requested");
        long totalBooks = bookService.count();
        List<BorrowRecord> borrows = borrowService.getAllBorrows();
        long totalBorrowed = borrows.size();
        List<BorrowerDetailDto> details = borrows.stream()
                .map(b -> new BorrowerDetailDto(
                        b.getId(),
                        b.getStudent() != null ? b.getStudent().getName() : "",
                        b.getStudent() != null ? b.getStudent().getEmail() : "",
                        b.getStudent() != null ? b.getStudent().getId() : null,
                        b.getBook() != null ? b.getBook().getTitle() : "",
                        b.getBook() != null ? b.getBook().getIsbn() : "",
                        b.getBorrowDate(),
                        b.getDueDate(),
                        b.isReturned()
                ))
                .collect(Collectors.toList());
        logger.debug("Dashboard: totalBooks={}, totalBorrowed={}", totalBooks, totalBorrowed);
        return ResponseEntity.ok(new AdminDashboardDto(totalBooks, totalBorrowed, details));
    }
}
