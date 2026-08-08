package com.cineverse.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

/**
 * The Movie entity. It maps to the "movies" table in the database
 * and carries all the field-level validation rules required by the assignment.
 */
@Entity
@Table(name = "movies")
@Schema(description = "Represents a movie in the CineVerse catalog")
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Auto-generated unique id", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @NotBlank(message = "Title is required")
    @Column(nullable = false)
    @Schema(description = "Title of the movie", example = "Inception")
    private String title;

    @NotBlank(message = "Genre is required")
    @Column(nullable = false)
    @Schema(description = "Genre of the movie", example = "Sci-Fi")
    private String genre;

    @NotBlank(message = "Language is required")
    @Column(nullable = false)
    @Schema(description = "Language of the movie", example = "English")
    private String language;

    @Min(value = 1900, message = "Release year must be 1900 or later")
    @Column(nullable = false)
    @Schema(description = "Year the movie was released", example = "2010")
    private Integer releaseYear;

    @DecimalMin(value = "0.0", message = "Rating must be at least 0.0")
    @DecimalMax(value = "10.0", message = "Rating cannot be more than 10.0")
    @Column(nullable = false)
    @Schema(description = "Rating between 0.0 and 10.0", example = "8.8")
    private Double rating;

    @Min(value = 1, message = "Duration must be at least 1 minute")
    @Column(nullable = false)
    @Schema(description = "Duration of the movie in minutes", example = "148")
    private Integer duration;

    @NotBlank(message = "Director is required")
    @Column(nullable = false)
    @Schema(description = "Director of the movie", example = "Christopher Nolan")
    private String director;

    /** Required by JPA. */
    public Movie() {
    }

    /** Convenience constructor used to build entities in tests / data seeding. */
    public Movie(Long id, String title, String genre, String language,
                 Integer releaseYear, Double rating, Integer duration, String director) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.language = language;
        this.releaseYear = releaseYear;
        this.rating = rating;
        this.duration = duration;
        this.director = director;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public Integer getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(Integer releaseYear) {
        this.releaseYear = releaseYear;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }
}
