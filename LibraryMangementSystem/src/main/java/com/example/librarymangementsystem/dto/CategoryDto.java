package com.example.librarymangementsystem.dto;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CategoryDto {
    @NotBlank(message = "Category name is required")
    private String name;
}

