package com.cineverse.repository;

import com.cineverse.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Spring Data JPA repository for the {@link Movie} entity.
 * Provides standard CRUD methods out of the box plus the custom
 * finder methods used by the bonus / filter endpoints.
 */
public interface MovieRepository extends JpaRepository<Movie, Long> {

    List<Movie> findByGenreIgnoreCase(String genre);

    List<Movie> findByLanguageIgnoreCase(String language);

    List<Movie> findByDirectorIgnoreCase(String director);

    List<Movie> findByRating(Double rating);

    List<Movie> findByReleaseYear(Integer releaseYear);

    /** Case-insensitive, contains-style search on the title. */
    List<Movie> findByTitleContainingIgnoreCase(String title);

    /** Ordered helper queries for the top-rated / latest bonuses. */
    List<Movie> findAllByOrderByRatingDesc();
    List<Movie> findAllByOrderByReleaseYearDesc();

    long countByGenreIgnoreCase(String genre);
}
