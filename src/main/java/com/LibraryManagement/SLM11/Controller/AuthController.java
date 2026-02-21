package com.LibraryManagement.SLM11.Controller;

import com.LibraryManagement.SLM11.dto.AuthRequest;
import com.LibraryManagement.SLM11.dto.AuthResponse;
import com.LibraryManagement.SLM11.model.AppUser;
import com.LibraryManagement.SLM11.repository.AppUserRepository;
import com.LibraryManagement.SLM11.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(AuthService authService, AppUserRepository appUserRepository, PasswordEncoder passwordEncoder) {
        this.authService = authService;
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /** Call GET /api/auth/check to verify backend is reachable (no auth required). */
    @GetMapping("/check")
    public java.util.Map<String, String> check() {
        return java.util.Map.of("status", "ok", "message", "Backend is running");
    }

    /** One-time seed: creates default admin and librarian if missing. Call once if login fails. */
    @PostMapping("/seed")
    public ResponseEntity<java.util.Map<String, String>> seed() {
        if (appUserRepository.findByEmail("admin@library.com").isEmpty()) {
            AppUser admin = new AppUser();
            admin.setEmail("admin@library.com");
            admin.setPasswordHash(passwordEncoder.encode("admin123"));
            admin.setRole("ADMIN");
            admin.setReferenceId(null);
            appUserRepository.save(admin);
        }
        if (appUserRepository.findByEmail("librarian@library.com").isEmpty()) {
            AppUser lib = new AppUser();
            lib.setEmail("librarian@library.com");
            lib.setPasswordHash(passwordEncoder.encode("lib123"));
            lib.setRole("LIBRARIAN");
            lib.setReferenceId(null);
            appUserRepository.save(lib);
        }
        return ResponseEntity.ok(java.util.Map.of("message", "Default users created. Use admin@library.com / admin123 or librarian@library.com / lib123"));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        return authService.login(request.getEmail(), request.getPassword())
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(401).build());
    }
}
