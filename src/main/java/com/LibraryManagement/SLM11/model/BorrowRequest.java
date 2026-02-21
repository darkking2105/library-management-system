package com.LibraryManagement.SLM11.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

// REST API — request DTO for POST /api/borrows (API Integration)
public class BorrowRequest {
    @NotNull  private Long studentId;
    @NotBlank private String isbn;

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
}