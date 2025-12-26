package com.example.librarymangementsystem.controller;

import com.example.librarymangementsystem.dto.AuthorDto;
import com.example.librarymangementsystem.model.Author;
import com.example.librarymangementsystem.service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/authors")
public class AuthorController {

    @Autowired
    private AuthorService authorService;

    @PostMapping
    public Author createAuthor(@Valid @RequestBody AuthorDto authorDto) {
        return authorService.createAuthor(authorDto);
    }
}
