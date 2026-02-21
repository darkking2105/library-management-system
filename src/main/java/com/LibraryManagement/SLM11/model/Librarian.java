package com.LibraryManagement.SLM11.model;

import jakarta.persistence.*;
// CONCEPT: OOPS — Inheritance (Librarian extends LibraryUser), Polymorphism (override getRole, getMaxBorrowLimit)

@Entity
@Table(name = "librarians")
public class Librarian extends LibraryUser {

    @Override
    public String getRole() { return "LIBRARIAN"; }

    @Override
    public int getMaxBorrowLimit() { return 10; }
}
