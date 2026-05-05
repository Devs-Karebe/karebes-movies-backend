package com.devs_karebe.movies.modules.health;

import java.time.LocalDateTime;

public record HealthResponse(
        String status,
        String message,
        LocalDateTime timestamp
) {}