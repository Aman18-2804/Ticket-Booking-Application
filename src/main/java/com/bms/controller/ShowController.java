package com.bms.controller;
import com.bms.dto.*;
import com.bms.service.ShowService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/shows") @RequiredArgsConstructor
public class ShowController {
    private final ShowService service;
    @GetMapping public ResponseEntity<ApiResponse<List<ShowResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.ok("Shows", service.getAll()));
    }
    @GetMapping("/{id}") public ResponseEntity<ApiResponse<ShowResponse>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok("Show", service.getById(id)));
    }
    @GetMapping("/movie/{movieId}") public ResponseEntity<ApiResponse<List<ShowResponse>>> byMovie(@PathVariable Long movieId) {
        return ResponseEntity.ok(ApiResponse.ok("Shows for movie", service.getByMovie(movieId)));
    }
    @GetMapping("/{id}/seats") public ResponseEntity<ApiResponse<List<SeatResponse>>> seats(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok("Seats", service.getSeats(id)));
    }
}
