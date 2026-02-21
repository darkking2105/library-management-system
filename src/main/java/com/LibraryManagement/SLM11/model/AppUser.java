package com.LibraryManagement.SLM11.model;

import jakarta.persistence.*;

/**
 * User for JWT authentication. role: ADMIN, LIBRARIAN, STUDENT.
 * referenceId: Student.id or Librarian.id for role STUDENT/LIBRARIAN; null for ADMIN.
 */
@Entity
@Table(name = "app_users", uniqueConstraints = @UniqueConstraint(columnNames = "email"))
public class AppUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String email;
    @Column(name = "password_hash", nullable = false)
    private String passwordHash;
    @Column(nullable = false)
    private String role;  // ADMIN, LIBRARIAN, STUDENT
    @Column(name = "reference_id")
    private Long referenceId;  // student id or librarian id

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public Long getReferenceId() { return referenceId; }
    public void setReferenceId(Long referenceId) { this.referenceId = referenceId; }
}
