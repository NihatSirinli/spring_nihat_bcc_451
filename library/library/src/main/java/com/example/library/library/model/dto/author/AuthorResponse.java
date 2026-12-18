package com.example.library.library.model.dto.author;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class AuthorResponse {
    private String fullname;
    private String country;
    private String style;

    public AuthorResponse(String fullname, String country, String style) {

    }
}
