package com.example.library.library.service;

import com.example.library.library.model.dto.author.AuthorResponse;
import com.example.library.library.model.entity.Author;
import com.example.library.library.repository.AuthorRepository;
import com.example.library.restapi.exceptions.NotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    public List<AuthorResponse> getAll() {
        return authorRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }
    public Page<AuthorResponse> getAllPaginated(
            int page,
            int size
    ) {
        Pageable pageable = PageRequest.of(page, size); // показываем page = 0, size = 5
        Page<Author> authors = authorRepository.findAll(pageable); // получаем

        return authors.map(this::convertToResponse);
    }




    public Author getById(Long id) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Author is not found: " + id));

        return author;
    }

    public Author create(Author author) {
        return authorRepository.save(author);
    }

    public Author update(Long id, Author newAuthor) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Author is not found: " + id));

        author.setFullname(newAuthor.getFullname());
        author.setCountry(newAuthor.getCountry());
        return authorRepository.save(author);
    }


    public void delete(Long id) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Author is not found: " + id));
        authorRepository.delete(author);
    }


    private AuthorResponse convertToResponse(Author author){
        return new AuthorResponse(
                author.getFullname(),
                author.getCountry(),
                author.getStyle()
        );
    }

}
