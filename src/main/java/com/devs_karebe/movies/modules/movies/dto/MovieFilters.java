package com.devs_karebe.movies.modules.movies.dto;

import com.devs_karebe.movies.modules.movies.MovieStatus;
import jakarta.validation.constraints.Size;

public record MovieFilters(
        MovieStatus status,
        String genre,
        @Size(max = 255, message = "Search term must not exceed 255 characters")
        String search
) {
}
