package com.example.library.library.model.dto.book;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookRequest {
    private String title;
    private String genre;
    private Double price;
    private Long authorId;
}