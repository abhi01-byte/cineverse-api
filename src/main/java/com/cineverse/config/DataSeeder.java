package com.cineverse.config;

import com.cineverse.entity.Movie;
import com.cineverse.repository.MovieRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.List;

/**
 * Seeds a handful of sample movies so the app is instantly demoable.
 * Only active when the "h2" profile is used, so the real MySQL database
 * used for the assignment stays clean.
 */
@Configuration
@Profile("h2")
public class DataSeeder {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);

    @Bean
    CommandLineRunner seedMovies(MovieRepository repository) {
        return args -> {
            if (repository.count() > 0) {
                log.info("Movies already present, skipping seed.");
                return;
            }
            List<Movie> movies = List.of(
                    new Movie(null, "Inception", "Sci-Fi", "English", 2010, 8.8, 148, "Christopher Nolan"),
                    new Movie(null, "The Dark Knight", "Action", "English", 2008, 9.0, 152, "Christopher Nolan"),
                    new Movie(null, "Interstellar", "Sci-Fi", "English", 2014, 8.7, 169, "Christopher Nolan"),
                    new Movie(null, "Parasite", "Thriller", "Korean", 2019, 8.5, 132, "Bong Joon-ho"),
                    new Movie(null, "The Godfather", "Crime", "English", 1972, 9.2, 175, "Francis Ford Coppola"),
                    new Movie(null, "3 Idiots", "Comedy", "Hindi", 2009, 8.4, 170, "Rajkumar Hirani"),
                    new Movie(null, "Baahubali 2", "Action", "Telugu", 2017, 8.2, 167, "S. S. Rajamouli"),
                    new Movie(null, "RRR", "Action", "Telugu", 2022, 7.9, 187, "S. S. Rajamouli"),
                    new Movie(null, "Spirited Away", "Animation", "Japanese", 2001, 8.6, 125, "Hayao Miyazaki"),
                    new Movie(null, "La La Land", "Musical", "English", 2016, 8.0, 128, "Damien Chazelle")
            );
            repository.saveAll(movies);
            log.info("Seeded {} sample movies for the H2 demo profile.", movies.size());
        };
    }
}
