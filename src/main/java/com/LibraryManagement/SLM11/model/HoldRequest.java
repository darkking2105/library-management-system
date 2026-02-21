package com.LibraryManagement.SLM11.model;

// Used with Collections Framework — Queue<HoldRequest> in BorrowService
public class HoldRequest {
    private Long studentId;
    private String isbn;
    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
}
