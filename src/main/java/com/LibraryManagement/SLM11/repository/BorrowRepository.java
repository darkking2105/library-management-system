package com.LibraryManagement.SLM11.repository;

import com.LibraryManagement.SLM11.model.BorrowRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

// Database & ORM — Spring Data JPA (Hibernate); MySQL backend
public interface BorrowRepository extends JpaRepository<BorrowRecord, Long> {

    List<BorrowRecord> findByStudent_Id(Long studentId);
    int countByStudent_Id(Long studentId);

    @Query("SELECT b FROM BorrowRecord b WHERE b.dueDate < :today AND b.returned = false")
    List<BorrowRecord> findOverdueBooks(@Param("today") LocalDate today);
}

