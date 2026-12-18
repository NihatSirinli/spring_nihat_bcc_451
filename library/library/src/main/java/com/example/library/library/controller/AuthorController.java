package com.example.library.library.controller;

import com.example.library.library.model.dto.author.AuthorResponse;
import com.example.library.library.model.entity.Author;
import com.example.library.library.service.AuthorService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @GetMapping("/authors")
    public List<AuthorResponse> getAllAuthors() {
        return authorService.getAll();
    }

    @GetMapping("/paginated")
    public Page<AuthorResponse> getAllPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        return authorService.getAllPaginated(page, size);
    }


    @GetMapping("/authors/{id}")
    public Author getAuthorById(@PathVariable Long id) {
        return authorService.getById(id);
    }

    @PostMapping("/authors/create")
    public Author creatAuthor(@RequestBody Author author) {
        return authorService.create(author);
    }

    @PutMapping("/authors/update/{id}")
    public Author creatAuthor(@PathVariable Long id, @RequestBody Author author) {
        return authorService.update(id,author);
    }

    @DeleteMapping("/authors/delete/{id}")
    public void deleteAuthor(@PathVariable Long id) {
        authorService.delete(id);
    }



}
