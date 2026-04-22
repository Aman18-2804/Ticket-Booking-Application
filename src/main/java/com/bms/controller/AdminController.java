package com.bms.controller;
import com.bms.dto.*;
import com.bms.service.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/admin") @RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {
    private final MovieService movieService;
    private final TheatreService theatreService;
    private final ShowService showService;
    private final BookingService bookingService;

    // Movies
    @PostMapping("/movies") public ResponseEntity<ApiResponse<MovieResponse>> addMovie(@Valid @RequestBody MovieRequest r) {
        return ResponseEntity.status(201).body(ApiResponse.ok("Movie created", movieService.create(r)));
    }
    @PutMapping("/movies/{id}") public ResponseEntity<ApiResponse<MovieResponse>> updateMovie(@PathVariable Long id, @Valid @RequestBody MovieRequest r) {
        return ResponseEntity.ok(ApiResponse.ok("Movie updated", movieService.update(id, r)));
    }
    @DeleteMapping("/movies/{id}") public ResponseEntity<ApiResponse<?>> deleteMovie(@PathVariable Long id) {
        movieService.delete(id); return ResponseEntity.ok(ApiResponse.ok("Movie removed"));
    }

    // Theatres
    @PostMapping("/theatres") public ResponseEntity<ApiResponse<TheatreResponse>> addTheatre(@Valid @RequestBody TheatreRequest r) {
        return ResponseEntity.status(201).body(ApiResponse.ok("Theatre created", theatreService.create(r)));
    }
    @DeleteMapping("/theatres/{id}") public ResponseEntity<ApiResponse<?>> deleteTheatre(@PathVariable Long id) {
        theatreService.delete(id); return ResponseEntity.ok(ApiResponse.ok("Theatre removed"));
    }

    // Shows
    @PostMapping("/shows") public ResponseEntity<ApiResponse<ShowResponse>> addShow(@Valid @RequestBody ShowRequest r) {
        return ResponseEntity.status(201).body(ApiResponse.ok("Show created", showService.create(r)));
    }
    @DeleteMapping("/shows/{id}") public ResponseEntity<ApiResponse<?>> deleteShow(@PathVariable Long id) {
        showService.delete(id); return ResponseEntity.ok(ApiResponse.ok("Show removed"));
    }

    // All bookings
    @GetMapping("/bookings") public ResponseEntity<ApiResponse<List<BookingResponse>>> allBookings() {
        return ResponseEntity.ok(ApiResponse.ok("All bookings", bookingService.allBookings()));
    }
}
