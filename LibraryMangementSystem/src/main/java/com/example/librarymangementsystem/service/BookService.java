package com.example.librarymangementsystem.service;

import com.example.librarymangementsystem.dto.BookDto;
import com.example.librarymangementsystem.model.Author;
import com.example.librarymangementsystem.model.Book;
import com.example.librarymangementsystem.model.Category;
import com.example.librarymangementsystem.repository.AuthorRepository;
import com.example.librarymangementsystem.repository.BookRepository;
import com.example.librarymangementsystem.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private AuthorRepository authorRepository;
    @Autowired
    private CategoryRepository categoryRepository;

    public Book createBook(BookDto bookDto) {
        // Create a new Book instance.
        Book book = new Book();
        book.setTitle(bookDto.getTitle());
        book.setPages(bookDto.getPages());

        // Retrieve the Author using its ID.
        Optional<Author> authorOpt = authorRepository.findById(bookDto.getAuthorId());
        // Check if the author is present, then set it.
        if (authorOpt.isPresent()) {
            book.setAuthor(authorOpt.get());
        }

        // Retrieve the Category using its ID.
        Optional<Category> categoryOpt = categoryRepository.findById(bookDto.getCategoryId());
        // Check if the category is present, then set it.
        if (categoryOpt.isPresent()) {
            book.setCategory(categoryOpt.get());
        }

        // Save the Book and return the result.
        return bookRepository.save(book);
    }


    public void addBook(Book book) {
        bookRepository.save(book);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book findBookByTitle(String title) {
        return bookRepository.findByTitle(title);
    }
}
