package com.bms.dto;
import com.bms.model.Show;
import lombok.*;
import java.time.LocalDateTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ShowResponse {
    private Long id;
    private Long movieId;
    private String movieTitle;
    private String moviePoster;
    private Long theatreId;
    private String theatreName;
    private String theatreCity;
    private LocalDateTime showTime;
    private double ticketPrice;
    private int availableSeats;
    private boolean active;

    public static ShowResponse from(Show s) {
        return ShowResponse.builder()
            .id(s.getId()).movieId(s.getMovie().getId())
            .movieTitle(s.getMovie().getTitle()).moviePoster(s.getMovie().getPosterUrl())
            .theatreId(s.getTheatre().getId()).theatreName(s.getTheatre().getName())
            .theatreCity(s.getTheatre().getCity())
            .showTime(s.getShowTime()).ticketPrice(s.getTicketPrice())
            .availableSeats(s.getAvailableSeats()).active(s.isActive())
            .build();
    }
}
