package com.devs_karebe.movies.modules.health;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/health")
public class HealthController {
    @GetMapping
    public ResponseEntity<HealthResponse> health(){
        HealthResponse res = new HealthResponse(
                "UP",
                "API is operational and all core endpoints are responding successfully",
                LocalDateTime.now()
        );
        return ResponseEntity.ok(res);
    }
}