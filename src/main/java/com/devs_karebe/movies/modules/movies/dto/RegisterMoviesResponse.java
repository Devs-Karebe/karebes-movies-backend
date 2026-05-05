package com.devs_karebe.movies.modules.movies.dto;

import com.devs_karebe.movies.modules.movies.MovieStatus;

import java.util.List;

public record RegisterMoviesResponse (
        String title,
        List<String> genres,
        MovieStatus status
){
}
