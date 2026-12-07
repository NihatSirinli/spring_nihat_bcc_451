package com.example.library.restapi.exceptions;

public class AuthorIsRequiredException extends RuntimeException {
    public AuthorIsRequiredException(String message) {
        super(message);
    }
}
