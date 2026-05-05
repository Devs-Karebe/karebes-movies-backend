package com.devs_karebe.movies.modules.movies.dto;

import com.devs_karebe.movies.modules.movies.MovieStatus;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

public record UpdateMovieRequest(
        @Size(max = 255, message = "Title must not exceed 255 characters")
        String title,
        
        List<String> genres,
        
        MovieStatus status
) {
}
