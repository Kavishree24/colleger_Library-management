package com.College_Library_management.repository;

import com.College_Library_management.entity.DepartmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<DepartmentEntity,Long> {
    boolean existsByDepartmentName(String departmentName);
    boolean existsByDepartmentNameAndIdNot(String departmentName, Long id);
}
