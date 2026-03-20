package com.College_Library_management.repository;

import com.College_Library_management.entity.AuthorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<AuthorEntity, Long> {

    boolean existsByAuthorName(String authorName);
}