package com.bms.model;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity @Table(name="shows")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Show {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="movie_id", nullable=false) private Movie movie;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="theatre_id", nullable=false) private Theatre theatre;
    @Column(nullable=false) private LocalDateTime showTime;
    @Column(nullable=false) private double ticketPrice;
    @Column(nullable=false) private int availableSeats;
    @Column(nullable=false) private boolean active = true;
    @OneToMany(mappedBy="show", cascade=CascadeType.ALL) private List<Seat> seats;
    @OneToMany(mappedBy="show", cascade=CascadeType.ALL) private List<Booking> bookings;
}
