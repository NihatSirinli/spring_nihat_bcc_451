package com.example.library.library.service;

import com.example.library.library.entity.Book;
import com.example.library.library.repository.BookRepository;
import com.example.library.library.restapi.exceptions.NotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BooksService {

    private final BookRepository repo;

    public BooksService(BookRepository repo) {
        this.repo = repo;
    }

    public List<Book> getAll() {
        return repo.findAll();
    }

    public Book getById(Long id) {
        Book book = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Book is not found: " + id));

        return book;
    }

    public Book create(Book book) {
        return repo.save(book);
    }
}
