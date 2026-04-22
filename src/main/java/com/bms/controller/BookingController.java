package com.bms.controller;
import com.bms.dto.*;
import com.bms.service.BookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/bookings") @RequiredArgsConstructor
public class BookingController {
    private final BookingService service;
    @PostMapping public ResponseEntity<ApiResponse<BookingResponse>> book(@Valid @RequestBody BookingRequest req) {
        return ResponseEntity.status(201).body(ApiResponse.ok("Booking confirmed!", service.book(req)));
    }
    @GetMapping("/my") public ResponseEntity<ApiResponse<List<BookingResponse>>> myBookings() {
        return ResponseEntity.ok(ApiResponse.ok("Your bookings", service.myBookings()));
    }
    @GetMapping("/{id}") public ResponseEntity<ApiResponse<BookingResponse>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok("Booking", service.getById(id)));
    }
    @PutMapping("/{id}/cancel") public ResponseEntity<ApiResponse<BookingResponse>> cancel(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok("Booking cancelled", service.cancel(id)));
    }
}
