package com.example.library.library.service;

import com.example.library.library.model.dto.book.BookRequest;
import com.example.library.library.model.dto.book.BookResponse;
import com.example.library.library.model.entity.Author;
import com.example.library.library.model.entity.Book;
import com.example.library.library.repository.AuthorRepository;
import com.example.library.library.repository.BookRepository;
import com.example.library.restapi.exceptions.AuthorIsRequiredException;
import com.example.library.restapi.exceptions.NotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookService(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    // CRUD methods
    public List<BookResponse> getAll() {
        return bookRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    public Page<BookResponse> getAllPaginated(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return bookRepository.findAll(pageable).map(this::convertToResponse);
    }

    public Book getById(Long id) {
        return findBook(id);
    }

    public Book create(Book book) {
        if (book.getAuthor() == null || book.getAuthor().getId() == null) {
            throw new AuthorIsRequiredException("Author is required!");
        }
        book.setAuthor(findAuthor(book.getAuthor().getId()));
        return bookRepository.save(book);
    }

    public BookResponse create(BookRequest request) {
        if (request.getAuthorId() == null) {
            throw new AuthorIsRequiredException("Author is required!");
        }
        Book book = new Book();
        book.setTitle(request.getTitle());
        book.setGenre(request.getGenre());
        book.setPrice(request.getPrice());
        book.setAuthor(findAuthor(request.getAuthorId()));
        return convertToResponse(bookRepository.save(book));
    }

    public Book update(Long id, Book newBook) {
        Book book = findBook(id);
        book.setTitle(newBook.getTitle());
        book.setGenre(newBook.getGenre());
        book.setPrice(newBook.getPrice());

        if (newBook.getAuthor() != null && newBook.getAuthor().getId() != null) {
            book.setAuthor(findAuthor(newBook.getAuthor().getId()));
        }
        return bookRepository.save(book);
    }

    public BookResponse update(Long id, BookRequest request) {
        Book book = findBook(id);
        book.setTitle(request.getTitle());
        book.setGenre(request.getGenre());
        book.setPrice(request.getPrice());

        if (request.getAuthorId() != null) {
            book.setAuthor(findAuthor(request.getAuthorId()));
        }
        return convertToResponse(bookRepository.save(book));
    }

    public void delete(Long id) {
        bookRepository.delete(findBook(id));
    }

    // Query methods
    public List<Book> getByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    public List<Book> getByGenre(String genre) {
        return bookRepository.findByGenreContainingIgnoreCase(genre);
    }

    public List<Book> getByMinPrice(Double minPrice) {
        return bookRepository.findByPriceGreaterThan(minPrice);
    }

    public List<Book> getByMaxPrice(Double maxPrice) {
        return bookRepository.findByPriceLessThan(maxPrice);
    }

    // Helpers
    private Book findBook(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Book is not found: " + id));
    }

    private Author findAuthor(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Author not found: " + id));
    }

    // DTO -> Entity
    private BookResponse convertToResponse(Book book) {
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getGenre(),
                book.getPrice(),
                book.getAuthor().getFullname()
        );
    }
}