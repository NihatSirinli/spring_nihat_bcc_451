package com.example.library.library.controller;

import com.example.library.library.model.dto.book.BookRequest;
import com.example.library.library.model.dto.book.BookResponse;
import com.example.library.library.model.entity.Book;
import com.example.library.library.service.BookService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }


    @GetMapping("/books")
    public List<BookResponse> getAllBooks() {
        return bookService.getAll();
    }

    @PostMapping("/")
    public BookResponse createBook(@RequestBody BookRequest bookRequest) { return bookService.create(bookRequest); }

    @PutMapping("/update/{id}")
    public BookResponse updateBook(@PathVariable Long id, @RequestBody BookRequest bookRequest) {
        return bookService.update(id,bookRequest);
    }

    @GetMapping("/paginated")
    public Page<BookResponse> getAllPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        return bookService.getAllPaginated(page, size);
    }


    @GetMapping("/books/{id}")
    public Book getBooksById(@PathVariable Long id) {
        return bookService.getById(id);
    }

    @PostMapping("/books/create")
    public Book creatAuthor(@RequestBody Book book) {
        return bookService.create(book);
    }

    @PutMapping("/books/update/{id}")
    public Book creatBook(@PathVariable Long id, @RequestBody Book book) {
        return bookService.update(id,book);
    }

    @DeleteMapping("/books/delete/{id}")
    public void deleteBook(@PathVariable Long id) {
        bookService.delete(id);
    }

    // Query Methods
    @GetMapping("/search")
    public List<Book> getBooksByTitle(@RequestParam String title) {
        return bookService.getByTitle(title);
    }

    @GetMapping("/search/{genre}")
    public List<Book> getBooksByGenre(@RequestParam String genre) { return bookService.getByGenre(genre); }

    @GetMapping("/price/greater")
    public List<Book> getBooksByMinPrice(@RequestParam Double price) {
        return bookService.getByMinPrice(price);
    }

    @GetMapping("/price/less")
    public List<Book> getBooksByMaxPrice(@RequestParam Double price) {
        return bookService.getByMaxPrice(price);
    }

}
