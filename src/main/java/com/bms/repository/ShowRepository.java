package com.bms.repository;
import com.bms.model.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDateTime;
import java.util.List;

public interface ShowRepository extends JpaRepository<Show, Long> {
    List<Show> findByMovieIdAndActiveTrue(Long movieId);
    List<Show> findByTheatreIdAndActiveTrue(Long theatreId);

    @Query("SELECT s FROM Show s WHERE s.movie.id = :movieId AND s.active = true AND s.showTime >= :from AND s.showTime < :to")
    List<Show> findByMovieAndDate(@Param("movieId") Long movieId,
        @Param("from") LocalDateTime from, @Param("to") LocalDateTime to);

    List<Show> findByActiveTrueOrderByShowTimeAsc();
}
