package com.cineverse.service;

import com.cineverse.dto.MovieRequestDto;
import com.cineverse.dto.MovieResponseDto;
import org.springframework.data.domain.Page;

import java.util.List;

/**
 * Business logic for movies. Controllers talk to this interface, not to JPA directly.
 */
public interface MovieService {

    MovieResponseDto createMovie(MovieRequestDto dto);

    /** All movies, optionally sorted by a field. */
    List<MovieResponseDto> getAllMovies(String sortBy);

    /** Paged movies with optional sorting. */
    Page<MovieResponseDto> getMoviesPage(int page, int size, String sortBy);

    MovieResponseDto getMovieById(Long id);

    MovieResponseDto updateMovie(Long id, MovieRequestDto dto);

    void deleteMovie(Long id);

    List<MovieResponseDto> getMoviesByGenre(String genre);

    List<MovieResponseDto> getMoviesByLanguage(String language);

    List<MovieResponseDto> getMoviesByDirector(String director);

    List<MovieResponseDto> getMoviesByRating(Double rating);

    List<MovieResponseDto> getMoviesByYear(Integer year);

    List<MovieResponseDto> searchMovies(String title);

    List<MovieResponseDto> getTopRatedMovies();

    List<MovieResponseDto> getLatestMovies();

    long countMoviesByGenre(String genre);
}
