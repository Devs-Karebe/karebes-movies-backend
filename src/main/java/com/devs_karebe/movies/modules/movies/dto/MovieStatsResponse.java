package com.devs_karebe.movies.modules.movies.dto;

import java.util.List;

public record MovieStatsResponse(
        int total,
        int pending,
        int watched,
        int next,
        List<GenreCount> genres
) {
    public record GenreCount(
            String genre,
            int count
    ) {
    }
}
