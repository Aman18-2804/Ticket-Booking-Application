package com.bms.service;
import com.bms.dto.*;
import com.bms.exception.*;
import com.bms.model.Movie;
import com.bms.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service @RequiredArgsConstructor
public class MovieService {
    private final MovieRepository repo;

    public List<MovieResponse> getAll() { return repo.findByActiveTrue().stream().map(MovieResponse::from).toList(); }

    public MovieResponse getById(Long id) {
        return MovieResponse.from(repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Movie not found: "+id)));
    }

    public List<MovieResponse> search(String q) {
        return repo.findByActiveTrueAndTitleContainingIgnoreCase(q).stream().map(MovieResponse::from).toList();
    }

    public List<MovieResponse> byGenre(String genre) {
        return repo.findByActiveTrueAndGenreIgnoreCase(genre).stream().map(MovieResponse::from).toList();
    }

    public MovieResponse create(MovieRequest req) {
        Movie m = Movie.builder().title(req.title).description(req.description)
            .genre(req.genre).language(req.language).durationMinutes(req.durationMinutes)
            .rating(req.rating).posterUrl(req.posterUrl).imdbRating(req.imdbRating).active(true).build();
        return MovieResponse.from(repo.save(m));
    }

    public MovieResponse update(Long id, MovieRequest req) {
        Movie m = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Movie not found: "+id));
        m.setTitle(req.title); m.setDescription(req.description); m.setGenre(req.genre);
        m.setLanguage(req.language); m.setDurationMinutes(req.durationMinutes);
        m.setRating(req.rating); m.setPosterUrl(req.posterUrl); m.setImdbRating(req.imdbRating);
        return MovieResponse.from(repo.save(m));
    }

    public void delete(Long id) {
        Movie m = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Movie not found: "+id));
        m.setActive(false); repo.save(m);
    }
}
