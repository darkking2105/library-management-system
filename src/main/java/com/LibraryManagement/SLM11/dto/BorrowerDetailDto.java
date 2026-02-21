package com.LibraryManagement.SLM11.dto;

import java.time.LocalDate;

public class BorrowerDetailDto {
    private Long borrowId;
    private String borrowerName;
    private String borrowerEmail;
    private Long studentId;
    private String bookTitle;
    private String bookIsbn;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private boolean returned;

    public BorrowerDetailDto(Long borrowId, String borrowerName, String borrowerEmail, Long studentId,
                             String bookTitle, String bookIsbn, LocalDate borrowDate, LocalDate dueDate, boolean returned) {
        this.borrowId = borrowId;
        this.borrowerName = borrowerName;
        this.borrowerEmail = borrowerEmail;
        this.studentId = studentId;
        this.bookTitle = bookTitle;
        this.bookIsbn = bookIsbn;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.returned = returned;
    }

    public Long getBorrowId() { return borrowId; }
    public String getBorrowerName() { return borrowerName; }
    public String getBorrowerEmail() { return borrowerEmail; }
    public Long getStudentId() { return studentId; }
    public String getBookTitle() { return bookTitle; }
    public String getBookIsbn() { return bookIsbn; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getDueDate() { return dueDate; }
    public boolean isReturned() { return returned; }
}
