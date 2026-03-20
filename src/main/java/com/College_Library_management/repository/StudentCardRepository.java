package com.College_Library_management.repository;

import com.College_Library_management.entity.StudentCardEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentCardRepository extends JpaRepository<StudentCardEntity , Long> {
    boolean existsByStudent_Id(Long studentId);
    boolean existsByCardNo(String cardNo);


}
