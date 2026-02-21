package com.LibraryManagement.SLM11.dto;

public class AuthResponse {
    private String token;
    private String email;
    private String role;
    private Long referenceId;

    public AuthResponse(String token, String email, String role, Long referenceId) {
        this.token = token;
        this.email = email;
        this.role = role;
        this.referenceId = referenceId;
    }

    public String getToken() { return token; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
    public Long getReferenceId() { return referenceId; }
}
