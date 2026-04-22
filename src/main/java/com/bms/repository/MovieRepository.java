package com.bms.repository;
import com.bms.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    List<Movie> findByActiveTrue();
    List<Movie> findByActiveTrueAndGenreIgnoreCase(String genre);
    List<Movie> findByActiveTrueAndTitleContainingIgnoreCase(String title);
}
