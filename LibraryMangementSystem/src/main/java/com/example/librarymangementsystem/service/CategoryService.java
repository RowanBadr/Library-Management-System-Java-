package com.example.librarymangementsystem.service;

import com.example.librarymangementsystem.dto.CategoryDto;
import com.example.librarymangementsystem.model.Category;
import com.example.librarymangementsystem.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    public Category createCategory(CategoryDto categoryDto) {
        Category category = new Category();
        category.setName(categoryDto.getName());
        return categoryRepository.save(category);
    }
}

