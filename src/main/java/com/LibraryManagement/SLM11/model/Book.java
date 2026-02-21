package com.LibraryManagement.SLM11.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import java.util.Arrays;

// ================================================================
// CONCEPT: Data Types — primitives (int, double, boolean, char), String
// CONCEPT: Arrays — String[] genres
// CONCEPT: Strings — title, author, isbn; methods like toUpperCase(), trim(), substring()
// CONCEPT: Database & ORM — Hibernate ORM, Entity Mapping & Configuration
// ================================================================

@Entity
@Table(name = "books")
public class Book {

    // ----- Data Types: Primitives -----
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // DB auto-increment; id ignored on POST
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)  // never use client-supplied id
    private Long id;                     // wrapper Long (reference type)
    private Double price;                // double primitive (wrapper for JPA)
    private Boolean available = true;    // boolean
    private String category;             // String (reference type) — e.g. "Science", "Fiction"
    /** Speculation/reference book: stays in library, not for loan. Librarian only. */
    private Boolean referenceOnly = false;

    // ----- Strings (reference type) -----
    private String title;
    private String author;
    private String isbn;

    // ----- Arrays — stores genre tags -----
    @Transient  // not persisted; could use @ElementCollection for DB
    private String[] genres;

    // ----- String manipulation (excluded from JSON so API returns only real fields) -----
    @JsonIgnore
    public String getFormattedTitle() {
        if (title == null) return "";
        return title.toUpperCase().trim();
    }

    @JsonIgnore
    public boolean isValidISBN() {
        return isbn != null && isbn.length() == 13
                && isbn.substring(0, 3).equals("978");
    }

    // ----- Getters / Setters (Encapsulation) -----
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    public Boolean getAvailable() { return available != null && available; }
    public void setAvailable(Boolean available) { this.available = available; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public Boolean getReferenceOnly() { return referenceOnly != null && referenceOnly; }
    public void setReferenceOnly(Boolean referenceOnly) { this.referenceOnly = referenceOnly; }
    public String[] getGenres() { return genres; }
    public void setGenres(String[] genres) { this.genres = genres; }
}
