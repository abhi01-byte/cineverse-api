-- ============================================================
-- CineVerse API - MySQL setup
-- Run this in MySQL (Workbench or CLI) BEFORE first app start,
-- or let Hibernate create the table automatically with ddl-auto=update.
-- ============================================================

-- 1) Create the database
CREATE DATABASE IF NOT EXISTS cineverse_db;
USE cineverse_db;

-- 2) Create the movies table (optional - Hibernate can do this too)
CREATE TABLE IF NOT EXISTS movies (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    title       VARCHAR(255) NOT NULL,
    genre       VARCHAR(255) NOT NULL,
    language    VARCHAR(255) NOT NULL,
    release_year INTEGER NOT NULL,
    rating      DOUBLE NOT NULL,
    duration    INTEGER NOT NULL,
    director    VARCHAR(255) NOT NULL
);

-- 3) Sample rows (helps when you take the "MySQL database screenshot")
INSERT INTO movies (title, genre, language, release_year, rating, duration, director) VALUES
('Inception',        'Sci-Fi',    'English', 2010, 8.8, 148, 'Christopher Nolan'),
('The Dark Knight',  'Action',    'English', 2008, 9.0, 152, 'Christopher Nolan'),
('Interstellar',     'Sci-Fi',    'English', 2014, 8.7, 169, 'Christopher Nolan'),
('Parasite',         'Thriller',  'Korean',  2019, 8.5, 132, 'Bong Joon-ho'),
('The Godfather',    'Crime',     'English', 1972, 9.2, 175, 'Francis Ford Coppola'),
('3 Idiots',         'Comedy',    'Hindi',   2009, 8.4, 170, 'Rajkumar Hirani'),
('Baahubali 2',      'Action',    'Telugu',  2017, 8.2, 167, 'S. S. Rajamouli'),
('RRR',              'Action',    'Telugu',  2022, 7.9, 187, 'S. S. Rajamouli'),
('Spirited Away',    'Animation', 'Japanese', 2001, 8.6, 125, 'Hayao Miyazaki'),
('La La Land',       'Musical',   'English', 2016, 8.0, 128, 'Damien Chazelle');

-- 4) Verify
SELECT * FROM movies ORDER BY rating DESC;
