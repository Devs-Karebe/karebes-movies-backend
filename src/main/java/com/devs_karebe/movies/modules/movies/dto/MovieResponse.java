package com.devs_karebe.movies.modules.movies.dto;

import com.devs_karebe.movies.modules.movies.MovieStatus;

import java.time.LocalDateTime;
import java.util.List;

public record MovieResponse(
        Long id,
        String title,
        List<String> genres,
        MovieStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
