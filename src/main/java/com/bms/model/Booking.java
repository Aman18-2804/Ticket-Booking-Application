package com.bms.model;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity @Table(name="bookings")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Booking {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="user_id", nullable=false) private User user;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="show_id", nullable=false) private Show show;
    @ElementCollection
    @CollectionTable(name="booking_seats", joinColumns=@JoinColumn(name="booking_id"))
    @Column(name="seat_number") private List<String> seatNumbers;
    @Column(nullable=false) private int totalSeats;
    @Column(nullable=false) private double totalAmount;
    @Enumerated(EnumType.STRING) @Column(nullable=false) private BookingStatus status;
    @Column(updatable=false) private LocalDateTime bookedAt;
    private String bookingRef;
    @PrePersist protected void onCreate() {
        bookedAt = LocalDateTime.now();
        bookingRef = "BMS" + System.currentTimeMillis();
    }
}
