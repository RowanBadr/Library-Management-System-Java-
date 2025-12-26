package com.example.librarymangementsystem.dto;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AuthorDto {
    @NotBlank(message = "Author name is required")
    private String name;
}

