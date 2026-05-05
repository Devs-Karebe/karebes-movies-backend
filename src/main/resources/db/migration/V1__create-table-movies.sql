-- V1__create_movies.sql

CREATE TABLE movies (
    id BIGSERIAL PRIMARY KEY,
    title TEXT NOT NULL,
    status VARCHAR(50) NOT NULL DEFAULT 'pending',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE movie_genres (
    movie_id BIGINT NOT NULL,
    genre TEXT NOT NULL,

    CONSTRAINT fk_movie_genres_movie
        FOREIGN KEY (movie_id)
            REFERENCES movies(id)
            ON DELETE CASCADE
);

-- Índices (ESSENCIAL pra performance)
CREATE INDEX idx_movie_genres_movie_id ON movie_genres(movie_id);
CREATE INDEX idx_movie_genres_genre ON movie_genres(genre);