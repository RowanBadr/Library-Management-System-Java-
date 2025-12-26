package com.example.librarymangementsystem.service;

import com.example.librarymangementsystem.dto.AuthorDto;
import com.example.librarymangementsystem.model.Author;
import com.example.librarymangementsystem.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthorService {

    @Autowired
    private AuthorRepository authorRepository;

    public Author createAuthor(AuthorDto authorDto) {
        Author author = new Author();
        author.setName(authorDto.getName());
        return authorRepository.save(author);
    }
}
