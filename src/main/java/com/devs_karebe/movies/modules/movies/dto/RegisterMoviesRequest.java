package com.devs_karebe.movies.modules.movies.dto;

import com.devs_karebe.movies.modules.movies.MovieStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import java.util.List;

public record RegisterMoviesRequest(
        @NotBlank(message = "Title is required")
        @Size(max = 255, message = "Title must not exceed 255 characters")
        String title,
        
        @NotEmpty(message = "At least one genre is required")
        List<String> genres,
        
        MovieStatus status
) {
}
