package com.bms.controller;
import com.bms.dto.*;
import com.bms.service.TheatreService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/theatres") @RequiredArgsConstructor
public class TheatreController {
    private final TheatreService service;
    @GetMapping public ResponseEntity<ApiResponse<List<TheatreResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.ok("Theatres", service.getAll()));
    }
    @GetMapping("/city/{city}") public ResponseEntity<ApiResponse<List<TheatreResponse>>> byCity(@PathVariable String city) {
        return ResponseEntity.ok(ApiResponse.ok("Theatres in " + city, service.getByCity(city)));
    }
}
