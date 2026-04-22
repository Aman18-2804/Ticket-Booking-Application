package com.bms.model;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity @Table(name="movies")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Movie {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false) private String title;
    @Column(length=1000)    private String description;
    @Column(nullable=false) private String genre;
    @Column(nullable=false) private String language;
    @Column(nullable=false) private int durationMinutes;
    @Column(nullable=false) private String rating;
    private String posterUrl;
    private double imdbRating;
    @Column(nullable=false) private boolean active = true;
    @Column(updatable=false) private LocalDateTime createdAt;
    @OneToMany(mappedBy="movie", cascade=CascadeType.ALL) private List<Show> shows;
    @PrePersist protected void onCreate() { createdAt = LocalDateTime.now(); }
}
