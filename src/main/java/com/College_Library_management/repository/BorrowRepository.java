package com.College_Library_management.repository;

import com.College_Library_management.entity.BorrowEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BorrowRepository extends JpaRepository<BorrowEntity,Long> {

    boolean existsByStudentIdAndBookIdAndReturnDateIsNull(Long studentId, Long bookId);
}