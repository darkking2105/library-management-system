package com.LibraryManagement.SLM11.service;

// ================================================================
// CONCEPT: Collections Framework — List, Map, Set, Queue
// ================================================================

import com.LibraryManagement.SLM11.model.Book;
import com.LibraryManagement.SLM11.model.BorrowRecord;
import com.LibraryManagement.SLM11.model.HoldRequest;
import com.LibraryManagement.SLM11.model.Student;
import com.LibraryManagement.SLM11.repository.BorrowRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class BorrowService {

    private static final Logger logger = LoggerFactory.getLogger(BorrowService.class);

    // ----- List — ordered, allows duplicates; stores borrow history -----
    private final List<BorrowRecord> borrowHistory = new ArrayList<>();

    // ----- Map — key-value; studentId -> list of borrowed books -----
    private final Map<Long, List<Book>> studentBorrows = new HashMap<>();

    // ----- Set — no duplicates; tracks unique ISBNs currently borrowed -----
    private final Set<String> catalogISBNs = new HashSet<>();

    // ----- Queue — FIFO; hold/waitlist for popular books -----
    private final Queue<HoldRequest> holdQueue = new LinkedList<>();

    private final BorrowRepository borrowRepository;
    private final StudentService studentService;

    public BorrowService(BorrowRepository borrowRepository, StudentService studentService) {
        this.borrowRepository = borrowRepository;
        this.studentService = studentService;
    }

    public BorrowRecord borrow(Long studentId, String isbn, BookService bookService) {
        logger.info("Borrow request: studentId={}, isbn={}", studentId, isbn);
        var studentOpt = studentService.findById(studentId);
        if (studentOpt.isEmpty()) {
            logger.warn("Borrow failed: student not found id={}", studentId);
            return null;
        }
        var bookOpt = bookService.findByIsbn(isbn);
        if (bookOpt.isEmpty()) {
            logger.warn("Borrow failed: book not found isbn={}", isbn);
            return null;
        }
        Book book = bookOpt.get();
        if (book.getReferenceOnly()) {
            logger.warn("Borrow failed: book is speculation/reference-only isbn={}", isbn);
            return null;
        }
        Student student = studentOpt.get();
        BorrowRecord record = new BorrowRecord();
        record.setStudent(student);
        record.setBook(book);
        record = borrowRepository.save(record);
        borrowHistory.add(record);
        studentBorrows.computeIfAbsent(studentId, k -> new ArrayList<>()).add(book);
        catalogISBNs.add(book.getIsbn());
        logger.info("Borrow created: recordId={}", record.getId());
        return record;
    }

    public List<BorrowRecord> getBorrowsByStudentId(Long studentId) {
        return borrowRepository.findByStudent_Id(studentId);
    }

    public List<BorrowRecord> getAllBorrows() {
        return borrowRepository.findAll();
    }

    @Transactional
    public void returnBook(Long id) {
        borrowRepository.findById(id).ifPresent(r -> {
            r.setReturned(true);
            borrowRepository.save(r);
            logger.info("Book returned: borrowId={}", id);
        });
    }

    public void addToHoldQueue(HoldRequest request) {
        holdQueue.offer(request);
    }

    public HoldRequest nextInLine() {
        return holdQueue.poll();
    }
}
