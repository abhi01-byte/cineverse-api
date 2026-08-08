package com.cineverse.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Outgoing payload returned by the API for every movie.
 * It never exposes internal entity details and keeps the API contract stable.
 */
@Schema(description = "A movie as returned by the API")
public class MovieResponseDto {

    @Schema(description = "Auto-generated unique id", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Title of the movie", example = "Inception")
    private String title;

    @Schema(description = "Genre of the movie", example = "Sci-Fi")
    private String genre;

    @Schema(description = "Language of the movie", example = "English")
    private String language;

    @Schema(description = "Year the movie was released", example = "2010")
    private Integer releaseYear;

    @Schema(description = "Rating between 0.0 and 10.0", example = "8.8")
    private Double rating;

    @Schema(description = "Duration of the movie in minutes", example = "148")
    private Integer duration;

    @Schema(description = "Director of the movie", example = "Christopher Nolan")
    private String director;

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
