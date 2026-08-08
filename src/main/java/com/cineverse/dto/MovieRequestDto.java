package com.cineverse.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

/**
 * Incoming payload for creating or updating a movie.
 * All validation annotations live here so that invalid input is
 * rejected before it ever reaches the database.
 */
@Schema(description = "Payload used to create or update a movie")
public class MovieRequestDto {

    @NotBlank(message = "Title is required")
    @Schema(description = "Title of the movie", example = "Inception")
    private String title;

    @NotBlank(message = "Genre is required")
    @Schema(description = "Genre of the movie", example = "Sci-Fi")
    private String genre;

    @NotBlank(message = "Language is required")
    @Schema(description = "Language of the movie", example = "English")
    private String language;

    @Min(value = 1900, message = "Release year must be 1900 or later")
    @Schema(description = "Year the movie was released", example = "2010")
    private Integer releaseYear;

    @DecimalMin(value = "0.0", message = "Rating must be at least 0.0")
    @DecimalMax(value = "10.0", message = "Rating cannot be more than 10.0")
    @Schema(description = "Rating between 0.0 and 10.0", example = "8.8")
    private Double rating;

    @Min(value = 1, message = "Duration must be at least 1 minute")
    @Schema(description = "Duration of the movie in minutes", example = "148")
    private Integer duration;

    @NotBlank(message = "Director is required")
    @Schema(description = "Director of the movie", example = "Christopher Nolan")
    private String director;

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
