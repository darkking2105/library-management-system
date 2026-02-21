package com.LibraryManagement.SLM11.config;

import com.LibraryManagement.SLM11.model.AppUser;
import com.LibraryManagement.SLM11.repository.AppUserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(DataLoader.class);

    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    public DataLoader(AppUserRepository appUserRepository, PasswordEncoder passwordEncoder) {
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        try {
            if (appUserRepository.findByEmail("admin@library.com").isEmpty()) {
                AppUser admin = new AppUser();
                admin.setEmail("admin@library.com");
                admin.setPasswordHash(passwordEncoder.encode("admin123"));
                admin.setRole("ADMIN");
                admin.setReferenceId(null);
                appUserRepository.save(admin);
                logger.info("Created default admin user: admin@library.com / admin123");
            }
            if (appUserRepository.findByEmail("librarian@library.com").isEmpty()) {
                AppUser lib = new AppUser();
                lib.setEmail("librarian@library.com");
                lib.setPasswordHash(passwordEncoder.encode("lib123"));
                lib.setRole("LIBRARIAN");
                lib.setReferenceId(null);
                appUserRepository.save(lib);
                logger.info("Created default librarian user: librarian@library.com / lib123");
            }
        } catch (Exception e) {
            logger.error("DataLoader failed to create default users. Ensure app_users table exists. Error: {}", e.getMessage());
        }
    }
}
