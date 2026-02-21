package com.LibraryManagement.SLM11.service;

// ================================================================
// CONCEPT: Optional — avoid NPE; orElseThrow()
// CONCEPT: Stream APIs — filter, map, mapToDouble, sorted, collect
// CONCEPT: Functional Programming — lambdas, method references, Predicate<T>
// CONCEPT: Exception Handling — try/catch/finally, custom exceptions
// CONCEPT: Logger Implementation — SLF4J Logger (info, debug, error)
// CONCEPT: Service Layer Design — business logic here; controllers delegate
// ================================================================

import com.LibraryManagement.SLM11.exception.BookNotFoundException;
import com.LibraryManagement.SLM11.exception.LibraryException;
import com.LibraryManagement.SLM11.model.Book;
import com.LibraryManagement.SLM11.repository.BookRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;

@Service
public class BookService {

    private static final Logger logger = LoggerFactory.getLogger(BookService.class);

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Optional<Book> findById(Long id) {
        return bookRepository.findById(id);
    }

    public Optional<Book> findByIsbn(String isbn) {
        return bookRepository.findByIsbn(isbn);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public long count() {
        return bookRepository.count();
    }

    /** New arrivals for student dashboard — latest 10 books. */
    public List<Book> getNewArrivals() {
        return bookRepository.findTop10ByOrderByIdDesc();
    }

    // ----- Stream API + Functional Programming (lambda, method reference) -----
    public List<Book> getAvailableScience(List<Book> books) {
        return books.stream()
                .filter(b -> "Science".equals(b.getCategory()))
                .filter(Book::getAvailable)
                .sorted(Comparator.comparing(Book::getTitle))
                .collect(Collectors.toList());
    }

    // ----- Stream — map, reduce (sum) -----
    public double getTotalValue(List<Book> books) {
        return books.stream()
                .mapToDouble(b -> b.getPrice() != null ? b.getPrice() : 0)
                .sum();
    }

    // ----- Functional interface — Predicate<Book> -----
    public List<Book> filterBooks(List<Book> books, Predicate<Book> criteria) {
        return books.stream().filter(criteria).collect(Collectors.toList());
    }

    // ----- Exception Handling — try/catch/finally; Optional.orElseThrow -----
    public Book findBookOrThrow(String isbn) {
        try {
            return bookRepository.findByIsbn(isbn)
                    .orElseThrow(() -> new BookNotFoundException(isbn));
        } catch (BookNotFoundException e) {
            logger.error("Book lookup failed: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.error("Unexpected error during book search", e);
            throw new LibraryException("Internal error", e);
        } finally {
            logger.info("findBookOrThrow completed for isbn: {}", isbn);
        }
    }

    public Book save(Book book) {
        logger.info("Saving book: {}", book.getTitle());
        try {
            Book saved = bookRepository.save(book);
            logger.debug("Saved book with id: {}", saved.getId());
            return saved;
        } catch (Exception e) {
            logger.error("Error saving book: {}", e.getMessage(), e);
            throw e;
        }
    }
}
