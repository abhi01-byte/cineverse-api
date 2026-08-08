package com.cineverse.controller;

import com.cineverse.dto.MovieRequestDto;
import com.cineverse.dto.MovieResponseDto;
import com.cineverse.service.MovieService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST controller exposing all movie endpoints.
 * Controller stays thin: it only parses requests and delegates to the service.
 */
@RestController
@RequestMapping("/movies")
@Tag(name = "Movie Controller", description = "Endpoints to manage movies in the CineVerse catalog")
public class MovieController {

    private final MovieService movieService;

    /** Constructor injection. */
    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @PostMapping
    @Operation(summary = "Create a new movie",
            description = "Creates a movie and returns it with its generated id. Body is validated.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Movie created successfully"),
            @ApiResponse(responseCode = "400", description = "Validation failed in the request body")
    })
    public ResponseEntity<MovieResponseDto> createMovie(@Valid @RequestBody MovieRequestDto dto) {
        return new ResponseEntity<>(movieService.createMovie(dto), HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Get all movies",
            description = "Returns all movies. Optional query params: page & size for pagination, "
                    + "sortBy to sort by any field (e.g. rating, title).")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Movies returned"),
            @ApiResponse(responseCode = "400", description = "Invalid sort field or page parameters")
    })
    public ResponseEntity<?> getMovies(
            @Parameter(description = "Page number (0-based). When present, a paged result is returned")
            @RequestParam(value = "page", required = false) Integer page,
            @Parameter(description = "Number of items per page (default 5)")
            @RequestParam(value = "size", defaultValue = "5") int size,
            @Parameter(description = "Field to sort by, e.g. rating, title")
            @RequestParam(value = "sortBy", required = false) String sortBy) {

        if (page != null) {
            Page<MovieResponseDto> result = movieService.getMoviesPage(page, size, sortBy);
            return ResponseEntity.ok(result);
        }
        return ResponseEntity.ok(movieService.getAllMovies(sortBy));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a single movie by id",
            description = "Returns one movie matching the given id or a 404 if it does not exist.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Movie found"),
            @ApiResponse(responseCode = "404", description = "Movie not found")
    })
    public ResponseEntity<MovieResponseDto> getMovieById(@PathVariable Long id) {
        return ResponseEntity.ok(movieService.getMovieById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing movie",
            description = "Replaces the fields of the movie with the given id. Body is validated.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Movie updated successfully"),
            @ApiResponse(responseCode = "400", description = "Validation failed in the request body"),
            @ApiResponse(responseCode = "404", description = "Movie not found")
    })
    public ResponseEntity<MovieResponseDto> updateMovie(@PathVariable Long id,
                                                        @Valid @RequestBody MovieRequestDto dto) {
        return ResponseEntity.ok(movieService.updateMovie(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a movie by id",
            description = "Deletes the movie with the given id or returns 404 if it does not exist.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Movie deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Movie not found")
    })
    public ResponseEntity<Void> deleteMovie(@PathVariable Long id) {
        movieService.deleteMovie(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/genre/{genre}")
    @Operation(summary = "Get movies by genre", description = "Case-insensitive genre match.")
    public ResponseEntity<List<MovieResponseDto>> getMoviesByGenre(@PathVariable String genre) {
        return ResponseEntity.ok(movieService.getMoviesByGenre(genre));
    }

    @GetMapping("/language/{language}")
    @Operation(summary = "Get movies by language", description = "Case-insensitive language match.")
    public ResponseEntity<List<MovieResponseDto>> getMoviesByLanguage(@PathVariable String language) {
        return ResponseEntity.ok(movieService.getMoviesByLanguage(language));
    }

    @GetMapping("/director/{director}")
    @Operation(summary = "Get movies by director", description = "Case-insensitive director match.")
    public ResponseEntity<List<MovieResponseDto>> getMoviesByDirector(@PathVariable String director) {
        return ResponseEntity.ok(movieService.getMoviesByDirector(director));
    }

    @GetMapping("/rating/{rating}")
    @Operation(summary = "Get movies by exact rating", description = "Rating must be between 0.0 and 10.0.")
    public ResponseEntity<List<MovieResponseDto>> getMoviesByRating(@PathVariable Double rating) {
        return ResponseEntity.ok(movieService.getMoviesByRating(rating));
    }

    @GetMapping("/year/{year}")
    @Operation(summary = "Get movies by release year", description = "Year must be 1900 or later.")
    public ResponseEntity<List<MovieResponseDto>> getMoviesByYear(@PathVariable Integer year) {
        return ResponseEntity.ok(movieService.getMoviesByYear(year));
    }

    // ---------------- Bonus endpoints ----------------

    @GetMapping("/search")
    @Operation(summary = "Search movies by title",
            description = "Case-insensitive partial match on the title. Pass ?title=Avengers")
    public ResponseEntity<List<MovieResponseDto>> searchMovies(
            @Parameter(description = "Title fragment to search for")
            @RequestParam("title") String title) {
        return ResponseEntity.ok(movieService.searchMovies(title));
    }

    @GetMapping("/top-rated")
    @Operation(summary = "Top rated movies",
            description = "Returns the top 10 movies ordered by rating descending.")
    public ResponseEntity<List<MovieResponseDto>> getTopRatedMovies() {
        return ResponseEntity.ok(movieService.getTopRatedMovies());
    }

    @GetMapping("/latest")
    @Operation(summary = "Latest movies",
            description = "Returns the 10 most recent movies ordered by release year descending.")
    public ResponseEntity<List<MovieResponseDto>> getLatestMovies() {
        return ResponseEntity.ok(movieService.getLatestMovies());
    }

    @GetMapping("/count/genre/{genre}")
    @Operation(summary = "Count movies by genre", description = "Returns the number of movies for a genre.")
    public ResponseEntity<Map<String, Long>> countMoviesByGenre(@PathVariable String genre) {
        return ResponseEntity.ok(Map.of("count", movieService.countMoviesByGenre(genre)));
    }
}
