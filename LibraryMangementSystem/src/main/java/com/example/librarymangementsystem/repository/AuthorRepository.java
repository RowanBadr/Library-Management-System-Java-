package com.example.librarymangementsystem.repository;

import com.example.librarymangementsystem.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, Long> {
}

