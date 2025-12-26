package com.example.librarymangementsystem.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class BookDto {
    @NotBlank(message = "Book title is required")
    private String title;

    @Min(value = 0, message = "Number of pages must be non-negative")
    private int pages;
    private Long authorId;
    private Long categoryId;
}

