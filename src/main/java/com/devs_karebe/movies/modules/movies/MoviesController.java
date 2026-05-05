package com.devs_karebe.movies.modules.movies;

import com.devs_karebe.movies.modules.movies.dto.*;
import com.devs_karebe.movies.shareds.response.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/movies")
public class MoviesController {

    private final MoviesService service;

    public MoviesController(
            MoviesService service
    ) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ApiResponse> register(
            @RequestBody @Valid RegisterMoviesRequest movie
    ){
        var data = service.create(movie);

        var res = ApiResponse.success(
                "Filme cadastrado com sucesso",
                data
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(res);
    }

    @GetMapping
    public ResponseEntity<ApiResponse> list(
            @RequestParam(required = false) MovieStatus status,
            @RequestParam(required = false) String genre,
            @RequestParam(required = false) String search
    ) {
        MovieFilters filters = new MovieFilters(status, genre, search);
        var data = service.findAll(filters);

        var res = ApiResponse.success("Movies retrieved successfully", data);
        return ResponseEntity.ok(res);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getById(@PathVariable Long id) {
        var data = service.findById(id);
        var res = ApiResponse.success("Movie retrieved successfully", data);
        return ResponseEntity.ok(res);
    }

    @PostMapping("/draw")
    public ResponseEntity<ApiResponse> drawRandom() {
        var data = service.drawRandom();
        var res = ApiResponse.success("Random movie selected", data);
        return ResponseEntity.ok(res);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse> updatePartial(
            @PathVariable Long id,
            @RequestBody @Valid UpdateMovieRequest updateRequest
    ) {
        var data = service.updatePartial(id, updateRequest);
        var res = ApiResponse.success("Movie updated successfully", data);
        return ResponseEntity.ok(res);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> delete(@PathVariable Long id) {
        service.delete(id);
        var res = ApiResponse.success("Movie deleted successfully");
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/stats")
    public ResponseEntity<ApiResponse> getStats() {
        var data = service.getStats();
        var res = ApiResponse.success("Statistics retrieved successfully", data);
        return ResponseEntity.ok(res);
    }
}
