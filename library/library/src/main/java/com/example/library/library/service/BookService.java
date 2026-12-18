package com.example.library.library.service;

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

    public BookService(BookRepository repo, AuthorRepository authorRepository) {
        this.bookRepository = repo;
        this.authorRepository = authorRepository;
    }

    // CRUD methods
    public List<BookResponse> getAll() {
        return bookRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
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

        book.setTitle(newBook.getTitle());
        book.setAuthor(newBook.getAuthor());

        if (newBook.getAuthor() != null && newBook.getAuthor().getId() != null) {
            Long authorId = newBook.getAuthor().getId();

            Author author = authorRepository.findById(authorId)
                    .orElseThrow(() -> new NotFoundException("Author not found: " + authorId));

            authorRepository.save(author);
        }

        return bookRepository.save(book);
    }

    public void delete(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Book is not found: " + id));
        bookRepository.delete(book);
    }

    // QUERY METHODS
    public List<Book> getByTitle(String title) { return bookRepository.findByTitleContainingIgnoreCase(title); }

    public List<Book> getByGenre(String genre) { return bookRepository.findByGenreContainingIgnoreCase(genre); }

    public List<Book> getByMinPrice(Double minPrice) { return bookRepository.findByPriceGreaterThan(minPrice); }

    public List<Book> getByMaxPrice(Double maxPrice) { return bookRepository.findByPriceLessThan(maxPrice); }


    public Page<BookResponse> getAllPaginated(
            int page,
            int size
    ) {
        Pageable pageable = PageRequest.of(page, size); // показываем
        Page<Book> books = bookRepository.findAll(pageable); // получаем

        return books.map(this::convertToResponse);
    }


    // DTO -> Entity
    private BookResponse convertToResponse(Book book){
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getGenre(),
                book.getPrice(),
                book.getAuthor().getFullname()
        );
    }


}
