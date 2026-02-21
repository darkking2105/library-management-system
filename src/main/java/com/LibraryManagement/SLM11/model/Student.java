package com.LibraryManagement.SLM11.model;

import jakarta.persistence.*;
import java.time.LocalDate;

// ================================================================
// CONCEPT: OOPS — Inheritance (Student extends LibraryUser)
// CONCEPT: OOPS — Polymorphism (method overriding: getRole(), getMaxBorrowLimit())
// ================================================================

@Entity
@Table(name = "students")
public class Student extends LibraryUser {

    private String studentId;
    private String department;
    /** Library pass renewal date — students can see this in their dashboard */
    private LocalDate libraryPassRenewalDate;

    @Override  // Polymorphism: method overriding
    public String getRole() { return "STUDENT"; }

    @Override
    public int getMaxBorrowLimit() { return 3; }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public LocalDate getLibraryPassRenewalDate() { return libraryPassRenewalDate; }
    public void setLibraryPassRenewalDate(LocalDate libraryPassRenewalDate) { this.libraryPassRenewalDate = libraryPassRenewalDate; }
}