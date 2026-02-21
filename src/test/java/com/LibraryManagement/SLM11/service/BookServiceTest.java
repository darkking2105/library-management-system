package com.LibraryManagement.SLM11.service;

// ================================================================
// CONCEPT: JUnit Testing — @Test, @Mock, @InjectMocks, assertions, Mockito
// ================================================================

import com.LibraryManagement.SLM11.exception.BookNotFoundException;
import com.LibraryManagement.SLM11.model.Book;
import com.LibraryManagement.SLM11.repository.BookRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    @Test
    @DisplayName("Should return book when valid ISBN provided")
    void testFindByIsbn_success() {
        Book mockBook = new Book();
        mockBook.setTitle("Clean Code");
        mockBook.setAuthor("Robert Martin");
        mockBook.setIsbn("9780132350884");
        when(bookRepository.findByIsbn("9780132350884")).thenReturn(Optional.of(mockBook));

        Optional<Book> result = bookService.findByIsbn("9780132350884");

        assertTrue(result.isPresent());
        assertEquals("Clean Code", result.get().getTitle());
        verify(bookRepository, times(1)).findByIsbn("9780132350884");
    }

    @Test
    @DisplayName("findBookOrThrow throws BookNotFoundException when ISBN not found")
    void testFindBookOrThrow_notFound() {
        when(bookRepository.findByIsbn(anyString())).thenReturn(Optional.empty());
        assertThrows(BookNotFoundException.class,
                () -> bookService.findBookOrThrow("0000000000000"));
    }
}
