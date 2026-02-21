package com.LibraryManagement.SLM11.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

// ================================================================
// CONCEPT: OOPS — Encapsulation (private fields, public getters/setters with validation)
// CONCEPT: OOPS — Polymorphism (abstract methods; subclasses provide behavior)
// ================================================================
@MappedSuperclass
public abstract class LibraryUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;
    private String name;
    private String email;
    private String password;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) {
        if (email != null && email.contains("@")) this.email = email;
        else throw new IllegalArgumentException("Invalid email");
    }
    @JsonIgnore  // never expose password in API response
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public abstract String getRole();
    public abstract int getMaxBorrowLimit();
}



