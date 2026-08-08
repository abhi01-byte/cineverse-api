package com.cineverse.service.impl;

import com.cineverse.dto.MovieRequestDto;
import com.cineverse.dto.MovieResponseDto;
import com.cineverse.entity.Movie;
import com.cineverse.exception.MovieNotFoundException;
import com.cineverse.repository.MovieRepository;
import com.cineverse.service.MovieService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

/**
 * Default implementation of {@link MovieService}.
 * Uses constructor injection (no @Autowired on fields) as required by the assignment.
 */
@Service
public class MovieServiceImpl implements MovieService {

    private static final int TOP_N = 10;
    private static final Set<String> SORTABLE_FIELDS = Set.of(
            "id", "title", "genre", "language", "releaseYear", "rating", "duration", "director");

    private final MovieRepository movieRepository;

    /** Constructor injection. */
    public MovieServiceImpl(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    @Override
    @Transactional
    public MovieResponseDto createMovie(MovieRequestDto dto) {
        Movie movie = new Movie();
        applyRequestToEntity(movie, dto);
        return toResponseDto(movieRepository.save(movie));
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovieResponseDto> getAllMovies(String sortBy) {
        Sort sort = buildSort(sortBy);
        return movieRepository.findAll(sort).stream().map(this::toResponseDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<MovieResponseDto> getMoviesPage(int page, int size, String sortBy) {
        Sort sort = buildSort(sortBy);
        Pageable pageable = PageRequest.of(page, size, sort);
        return movieRepository.findAll(pageable).map(this::toResponseDto);
    }

    @Override
    @Transactional(readOnly = true)
    public MovieResponseDto getMovieById(Long id) {
        Movie movie = findMovieOrThrow(id);
        return toResponseDto(movie);
    }

    @Override
    @Transactional
    public MovieResponseDto updateMovie(Long id, MovieRequestDto dto) {
        Movie movie = findMovieOrThrow(id);
        applyRequestToEntity(movie, dto);
        return toResponseDto(movieRepository.save(movie));
    }

    @Override
    @Transactional
    public void deleteMovie(Long id) {
        Movie movie = findMovieOrThrow(id);
        movieRepository.delete(movie);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovieResponseDto> getMoviesByGenre(String genre) {
        return movieRepository.findByGenreIgnoreCase(genre).stream().map(this::toResponseDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovieResponseDto> getMoviesByLanguage(String language) {
        return movieRepository.findByLanguageIgnoreCase(language).stream().map(this::toResponseDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovieResponseDto> getMoviesByDirector(String director) {
        return movieRepository.findByDirectorIgnoreCase(director).stream().map(this::toResponseDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovieResponseDto> getMoviesByRating(Double rating) {
        if (rating == null || rating < 0.0 || rating > 10.0) {
            throw new IllegalArgumentException("Rating must be between 0.0 and 10.0");
        }
        return movieRepository.findByRating(rating).stream().map(this::toResponseDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovieResponseDto> getMoviesByYear(Integer year) {
        if (year == null || year < 1900) {
            throw new IllegalArgumentException("Year must be 1900 or later");
        }
        return movieRepository.findByReleaseYear(year).stream().map(this::toResponseDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovieResponseDto> searchMovies(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title query parameter must not be empty");
        }
        return movieRepository.findByTitleContainingIgnoreCase(title).stream().map(this::toResponseDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovieResponseDto> getTopRatedMovies() {
        return movieRepository.findAllByOrderByRatingDesc().stream()
                .limit(TOP_N).map(this::toResponseDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovieResponseDto> getLatestMovies() {
        return movieRepository.findAllByOrderByReleaseYearDesc().stream()
                .limit(TOP_N).map(this::toResponseDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public long countMoviesByGenre(String genre) {
        return movieRepository.countByGenreIgnoreCase(genre);
    }

    // ------------------------------------------------------------------
    // Helpers
    // ------------------------------------------------------------------

    private Movie findMovieOrThrow(Long id) {
        return movieRepository.findById(id)
                .orElseThrow(() -> MovieNotFoundException.forId(id));
    }

    private Sort buildSort(String sortBy) {
        if (sortBy == null || sortBy.isBlank()) {
            return Sort.unsorted();
        }
        if (!SORTABLE_FIELDS.contains(sortBy)) {
            throw new IllegalArgumentException("Invalid sort field: '" + sortBy
                    + "'. Allowed fields are: " + SORTABLE_FIELDS);
        }
        return Sort.by(Sort.Direction.ASC, sortBy);
    }

    private void applyRequestToEntity(Movie movie, MovieRequestDto dto) {
        movie.setTitle(dto.getTitle());
        movie.setGenre(dto.getGenre());
        movie.setLanguage(dto.getLanguage());
        movie.setReleaseYear(dto.getReleaseYear());
        movie.setRating(dto.getRating());
        movie.setDuration(dto.getDuration());
        movie.setDirector(dto.getDirector());
    }

    private MovieResponseDto toResponseDto(Movie movie) {
        MovieResponseDto dto = new MovieResponseDto();
        dto.setId(movie.getId());
        dto.setTitle(movie.getTitle());
        dto.setGenre(movie.getGenre());
        dto.setLanguage(movie.getLanguage());
        dto.setReleaseYear(movie.getReleaseYear());
        dto.setRating(movie.getRating());
        dto.setDuration(movie.getDuration());
        dto.setDirector(movie.getDirector());
        return dto;
    }
}
