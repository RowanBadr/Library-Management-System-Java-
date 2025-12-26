package com.example.librarymangementsystem.controller;

import com.example.librarymangementsystem.model.Book;
import com.example.librarymangementsystem.service.BookService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.librarymangementsystem.dto.BookDto;
import com.example.librarymangementsystem.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;



@RestController
//@RequestMapping("/api/v1/books")
@RequestMapping("/books")

public class BookController {
    @Autowired
    private BookService bookService;

    @PostMapping
    public Book createBook(@Valid @RequestBody BookDto bookDto) {
        return bookService.createBook(bookDto);
    }


    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    @GetMapping("/search")
    public Book findBookByTitle(@RequestParam String title) {
        return bookService.findBookByTitle(title);
    }
}


