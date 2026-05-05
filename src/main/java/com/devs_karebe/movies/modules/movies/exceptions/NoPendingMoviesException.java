package com.devs_karebe.movies.modules.movies.exceptions;

public class NoPendingMoviesException extends RuntimeException {
    public NoPendingMoviesException(String message) {
        super(message);
    }
}
