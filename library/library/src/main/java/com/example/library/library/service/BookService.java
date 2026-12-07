package com.example.library.library.service;

import com.example.library.library.entity.Author;
import com.example.library.library.entity.Book;
import com.example.library.library.repository.AuthorRepository;
import com.example.library.library.repository.BookRepository;
import com.example.library.restapi.exceptions.AuthorIsRequiredException;
import com.example.library.restapi.exceptions.NotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    private final AuthorRepository authorRepository;

    public BookService(BookRepository repo, AuthorRepository authorRepository) {
        this.bookRepository = repo;
        this.authorRepository = authorRepository;
    }

    public List<Book> getAll() {
        return bookRepository.findAll();
    }

    public Book getById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Book is not found: " + id));

        return book;
    }

    public Book create(Book book) {

        if (book.getAuthor() == null || book.getAuthor().getId() == null) {
            throw new AuthorIsRequiredException("Author is required!");
        }
        Long authorId = book.getAuthor().getId();

        Author author = authorRepository.findById(authorId)
                .orElseThrow(() -> new NotFoundException("Author Not Found: " + authorId));

                book.setAuthor(author);
        return bookRepository.save(book);
    }


    public Book update(Long id, Book newBook) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Book is not found: " + id));

        book.setId(newBook.getId());
        book.setTitle(newBook.getTitle());
        book.setAuthor(newBook.getAuthor());
        book.setPrice(newBook.getPrice());

        return bookRepository.save(book);
    }

    public void delete(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Book is not found: " + id));
        bookRepository.deleteById(id);
    }
}
