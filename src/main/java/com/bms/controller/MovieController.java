package com.bms.controller;
import com.bms.dto.*;
import com.bms.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/movies") @RequiredArgsConstructor
public class MovieController {
    private final MovieService service;
    @GetMapping public ResponseEntity<ApiResponse<List<MovieResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.ok("Movies fetched", service.getAll()));
    }
    @GetMapping("/{id}") public ResponseEntity<ApiResponse<MovieResponse>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok("Movie fetched", service.getById(id)));
    }
    @GetMapping("/search") public ResponseEntity<ApiResponse<List<MovieResponse>>> search(@RequestParam String q) {
        return ResponseEntity.ok(ApiResponse.ok("Results", service.search(q)));
    }
    @GetMapping("/genre/{genre}") public ResponseEntity<ApiResponse<List<MovieResponse>>> byGenre(@PathVariable String genre) {
        return ResponseEntity.ok(ApiResponse.ok("Movies by genre", service.byGenre(genre)));
    }
}
