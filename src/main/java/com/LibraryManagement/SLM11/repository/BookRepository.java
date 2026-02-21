package com.LibraryManagement.SLM11.repository;

import com.LibraryManagement.SLM11.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

// Used by BookService — Spring Data JPA (Hibernate) provides implementation (IoC)
public interface BookRepository extends JpaRepository<Book, Long> {

    Optional<Book> findByIsbn(String isbn);
    List<Book> findByCategory(String category);
    List<Book> findTop10ByOrderByIdDesc();
}
