package com.LibraryManagement.SLM11.service;

import com.LibraryManagement.SLM11.model.AppUser;
import com.LibraryManagement.SLM11.model.Student;
import com.LibraryManagement.SLM11.repository.AppUserRepository;
import com.LibraryManagement.SLM11.repository.StudentRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private static final String DEFAULT_STUDENT_PASSWORD = "student123";

    private final StudentRepository studentRepository;
    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    public StudentService(StudentRepository studentRepository, AppUserRepository appUserRepository, PasswordEncoder passwordEncoder) {
        this.studentRepository = studentRepository;
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Optional<Student> findById(Long id) {
        return studentRepository.findById(id);
    }

    public Optional<Student> findByStudentId(String studentId) {
        return studentRepository.findByStudentId(studentId);
    }

    public Student save(Student student) {
        student = studentRepository.save(student);
        if (student.getEmail() != null && appUserRepository.findByEmail(student.getEmail()).isEmpty()) {
            AppUser user = new AppUser();
            user.setEmail(student.getEmail());
            user.setPasswordHash(passwordEncoder.encode(DEFAULT_STUDENT_PASSWORD));
            user.setRole("STUDENT");
            user.setReferenceId(student.getId());
            appUserRepository.save(user);
        }
        return student;
    }

    public void deleteById(Long id) {
        studentRepository.deleteById(id);
    }
}
