package com.cineverse.exception;

/**
 * Thrown when a movie cannot be found by its id (or any filter).
 * Handled globally by {@link GlobalExceptionHandler} and translated into a 404 response.
 */
public class MovieNotFoundException extends RuntimeException {

    public MovieNotFoundException(String message) {
        super(message);
    }

    public static MovieNotFoundException forId(Long id) {
        return new MovieNotFoundException("Movie not found with id: " + id);
    }
}
