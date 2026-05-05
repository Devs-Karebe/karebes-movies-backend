package com.devs_karebe.movies.modules.movies;

import com.devs_karebe.movies.modules.movies.dto.*;
import com.devs_karebe.movies.modules.movies.exceptions.MovieAlreadyExistsException;
import com.devs_karebe.movies.modules.movies.exceptions.MovieNotFoundException;
import com.devs_karebe.movies.modules.movies.exceptions.NoPendingMoviesException;
import jakarta.transaction.Transactional;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

@Service
public class MoviesService {
    private final MoviesRepository repository;

    public MoviesService(
            MoviesRepository moviesRepository
    ){
        this.repository = moviesRepository;
    }

    @Transactional
    public RegisterMoviesResponse create(RegisterMoviesRequest data){
        if (repository.existsByTitle(data.title())){
            throw new MovieAlreadyExistsException("Movie with title '" + data.title() + "' already exists");
        }

        MovieStatus status = data.status() != null ? data.status() : MovieStatus.pending;
        
        MoviesEntity movie = new MoviesEntity(
                data.title(),
                data.genres(),
                status
        );

        repository.save(movie);

        return new RegisterMoviesResponse(
                movie.getTitle(),
                movie.getGenres(),
                movie.getStatus()
        );
    }

    public List<MovieResponse> findAll(MovieFilters filters) {
        List<MoviesEntity> movies = repository.findAllWithFilters(
                filters.status() != null ? filters.status().name() : null,
                filters.genre(),
                filters.search()
        );
        
        return movies.stream()
                .sorted(Comparator.comparing(MoviesEntity::getCreatedAt))
                .map(this::toMovieResponse)
                .collect(Collectors.toList());
    }

    public MovieResponse findById(Long id) {
        MoviesEntity movie = repository.findById(id)
                .orElseThrow(() -> new MovieNotFoundException("Movie with id " + id + " not found"));
        
        return toMovieResponse(movie);
    }

    @Transactional
    public MovieResponse drawRandom() {
        List<MoviesEntity> pendingMovies = repository.findByStatus(MovieStatus.pending);
        
        if (pendingMovies.isEmpty()) {
            throw new NoPendingMoviesException("No pending movies available for draw");
        }
        
        int randomIndex = ThreadLocalRandom.current().nextInt(pendingMovies.size());
        MoviesEntity selectedMovie = pendingMovies.get(randomIndex);
        
        return toMovieResponse(selectedMovie);
    }

    @Transactional
    public MovieResponse updatePartial(Long id, UpdateMovieRequest data) {
        MoviesEntity movie = repository.findById(id)
                .orElseThrow(() -> new MovieNotFoundException("Movie with id " + id + " not found"));
        
        boolean hasChanges = false;
        
        if (data.title() != null && !data.title().equals(movie.getTitle())) {
            if (repository.existsByTitle(data.title()) && !data.title().equals(movie.getTitle())) {
                throw new MovieAlreadyExistsException("Movie with title '" + data.title() + "' already exists");
            }
            movie.setTitle(data.title());
            hasChanges = true;
        }
        
        if (data.genres() != null && !data.genres().equals(movie.getGenres())) {
            movie.setGenres(data.genres());
            hasChanges = true;
        }
        
        if (data.status() != null && !data.status().equals(movie.getStatus())) {
            movie.setStatus(data.status());
            hasChanges = true;
        }
        
        if (hasChanges) {
            repository.save(movie);
        }
        
        return toMovieResponse(movie);
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new MovieNotFoundException("Movie with id " + id + " not found");
        }
        
        repository.deleteById(id);
    }

    public MovieStatsResponse getStats() {
        List<MoviesEntity> allMovies = repository.findAll();
        
        Map<String, Long> genreCounts = allMovies.stream()
                .flatMap(movie -> movie.getGenres().stream())
                .collect(Collectors.groupingBy(
                        genre -> genre,
                        Collectors.counting()
                ));
        
        List<MovieStatsResponse.GenreCount> sortedGenres = genreCounts.entrySet().stream()
                .map(entry -> new MovieStatsResponse.GenreCount(entry.getKey(), entry.getValue().intValue()))
                .sorted(Comparator.comparing(MovieStatsResponse.GenreCount::count).reversed())
                .collect(Collectors.toList());
        
        int total = allMovies.size();
        int pending = (int) allMovies.stream().filter(m -> m.getStatus() == MovieStatus.pending).count();
        int watched = (int) allMovies.stream().filter(m -> m.getStatus() == MovieStatus.watched).count();
        int next = (int) allMovies.stream().filter(m -> m.getStatus() == MovieStatus.next).count();
        
        return new MovieStatsResponse(total, pending, watched, next, sortedGenres);
    }

    private MovieResponse toMovieResponse(MoviesEntity movie) {
        return new MovieResponse(
                movie.getId(),
                movie.getTitle(),
                movie.getGenres(),
                movie.getStatus(),
                movie.getCreatedAt(),
                movie.getUpdatedAt()
        );
    }
}
