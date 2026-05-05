package com.devs_karebe.movies.modules.movies;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface MoviesRepository extends JpaRepository<MoviesEntity, Long>, JpaSpecificationExecutor<MoviesEntity> {
    
    boolean existsByTitle(String title);
    
    List<MoviesEntity> findByStatus(MovieStatus status);
    
    @Query(value = "SELECT m.* FROM movies m WHERE " +
           "(:status IS NULL OR m.status = CAST(:status AS VARCHAR)) AND " +
           "(:genre IS NULL OR EXISTS(SELECT 1 FROM movie_genres g WHERE g.movie_id = m.id AND g.genre = :genre)) AND " +
           "(:search IS NULL OR LOWER(m.title::text) LIKE LOWER(CONCAT('%', :search, '%')))", 
           nativeQuery = true)
    List<MoviesEntity> findAllWithFilters(
            @Param("status") String status,
            @Param("genre") String genre,
            @Param("search") String search
    );
}
