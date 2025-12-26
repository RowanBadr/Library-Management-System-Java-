package com.example.librarymangementsystem.repository;

import com.example.librarymangementsystem.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}


