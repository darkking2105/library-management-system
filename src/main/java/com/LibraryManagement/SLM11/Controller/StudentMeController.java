package com.LibraryManagement.SLM11.Controller;

// ================================================================
// CONCEPT: Role-Based — STUDENT only; student sees own borrows, pass renewal, new arrivals
// CONCEPT: Logger Implementation — log student dashboard access
// ================================================================

import com.LibraryManagement.SLM11.model.BorrowRecord;
import com.LibraryManagement.SLM11.model.Student;
import com.LibraryManagement.SLM11.service.BorrowService;
import com.LibraryManagement.SLM11.service.StudentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/students/me")
public class StudentMeController {

    private static final Logger logger = LoggerFactory.getLogger(StudentMeController.class);

    private final BorrowService borrowService;
    private final StudentService studentService;

    public StudentMeController(BorrowService borrowService, StudentService studentService) {
        this.borrowService = borrowService;
        this.studentService = studentService;
    }

    private Long getStudentIdFromRequest(HttpServletRequest request) {
        Object ref = request.getAttribute("jwtRefId");
        if (ref == null) return null;
        return ref instanceof Long ? (Long) ref : Long.valueOf(ref.toString());
    }

    /** My borrowed books with deadlines. */
    @GetMapping("/borrows")
    public ResponseEntity<List<BorrowRecord>> myBorrows(HttpServletRequest request) {
        Long studentId = getStudentIdFromRequest(request);
        if (studentId == null) return ResponseEntity.status(403).build();
        logger.info("Student me/borrows requested for studentId={}", studentId);
        List<BorrowRecord> list = borrowService.getBorrowsByStudentId(studentId);
        return ResponseEntity.ok(list);
    }

    /** Library pass renewal date. */
    @GetMapping("/pass")
    public ResponseEntity<Map<String, Object>> myPass(HttpServletRequest request) {
        Long studentId = getStudentIdFromRequest(request);
        if (studentId == null) return ResponseEntity.status(403).build();
        logger.info("Student me/pass requested for studentId={}", studentId);
        Optional<Student> opt = studentService.findById(studentId);
        if (opt.isEmpty()) return ResponseEntity.notFound().build();
        Student s = opt.get();
        Map<String, Object> map = new HashMap<>();
        map.put("libraryPassRenewalDate", s.getLibraryPassRenewalDate());
        map.put("studentName", s.getName());
        return ResponseEntity.ok(map);
    }
}
