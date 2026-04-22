package com.bms.dto;
import com.bms.model.Movie;
import lombok.*;
import java.time.LocalDateTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class MovieResponse {
    private Long id;
    private String title;
    private String description;
    private String genre;
    private String language;
    private int durationMinutes;
    private String rating;
    private String posterUrl;
    private double imdbRating;
    private boolean active;
    private LocalDateTime createdAt;

    public static MovieResponse from(Movie m) {
        return MovieResponse.builder()
            .id(m.getId()).title(m.getTitle()).description(m.getDescription())
            .genre(m.getGenre()).language(m.getLanguage())
            .durationMinutes(m.getDurationMinutes()).rating(m.getRating())
            .posterUrl(m.getPosterUrl()).imdbRating(m.getImdbRating())
            .active(m.isActive()).createdAt(m.getCreatedAt())
            .build();
    }
}
