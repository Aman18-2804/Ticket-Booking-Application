package com.bms.service;
import com.bms.dto.*;
import com.bms.exception.ResourceNotFoundException;
import com.bms.model.Theatre;
import com.bms.repository.TheatreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service @RequiredArgsConstructor
public class TheatreService {
    private final TheatreRepository repo;

    public List<TheatreResponse> getAll() { return repo.findAll().stream().map(TheatreResponse::from).toList(); }
    public List<TheatreResponse> getByCity(String city) { return repo.findByCityIgnoreCase(city).stream().map(TheatreResponse::from).toList(); }
    public TheatreResponse getById(Long id) {
        return TheatreResponse.from(repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Theatre not found")));
    }
    public TheatreResponse create(TheatreRequest req) {
        Theatre t = Theatre.builder().name(req.name).location(req.location).city(req.city).totalSeats(req.totalSeats).build();
        return TheatreResponse.from(repo.save(t));
    }
    public void delete(Long id) { repo.deleteById(id); }
}
