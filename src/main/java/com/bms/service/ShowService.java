package com.bms.service;
import com.bms.dto.*;
import com.bms.exception.*;
import com.bms.model.*;
import com.bms.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service @RequiredArgsConstructor
public class ShowService {
    private final ShowRepository showRepo;
    private final MovieRepository movieRepo;
    private final TheatreRepository theatreRepo;
    private final SeatRepository seatRepo;

    public List<ShowResponse> getAll() {
        return showRepo.findByActiveTrueOrderByShowTimeAsc().stream().map(ShowResponse::from).toList();
    }

    public ShowResponse getById(Long id) {
        return ShowResponse.from(showRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Show not found")));
    }

    public List<ShowResponse> getByMovie(Long movieId) {
        return showRepo.findByMovieIdAndActiveTrue(movieId).stream().map(ShowResponse::from).toList();
    }

    public List<SeatResponse> getSeats(Long showId) {
        return seatRepo.findByShowId(showId).stream().map(SeatResponse::from).toList();
    }

    public ShowResponse create(ShowRequest req) {
        Movie movie = movieRepo.findById(req.movieId).orElseThrow(() -> new ResourceNotFoundException("Movie not found"));
        Theatre theatre = theatreRepo.findById(req.theatreId).orElseThrow(() -> new ResourceNotFoundException("Theatre not found"));
        Show show = showRepo.save(Show.builder().movie(movie).theatre(theatre)
            .showTime(req.showTime).ticketPrice(req.ticketPrice)
            .availableSeats(req.totalSeats).active(true).build());

        // Auto-generate seats
        String[] rows = {"A","B","C","D","E","F","G","H","I","J"};
        int perRow = req.totalSeats / rows.length;
        for (String row : rows)
            for (int i = 1; i <= perRow; i++)
                seatRepo.save(Seat.builder().show(show).seatNumber(row+i).seatRow(row).status(SeatStatus.AVAILABLE).build());

        return ShowResponse.from(show);
    }

    public void delete(Long id) {
        Show s = showRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Show not found"));
        s.setActive(false); showRepo.save(s);
    }
}
