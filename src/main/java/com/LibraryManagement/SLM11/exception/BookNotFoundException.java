package com.LibraryManagement.SLM11.exception;

// Exception Handling — custom exception for 404 book lookup
public class BookNotFoundException extends RuntimeException {
    public BookNotFoundException(String isbn) {
        super("Book not found with ISBN: " + isbn);
    }
}

