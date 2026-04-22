package com.bms.model;
import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name="seats")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Seat {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="show_id", nullable=false) private Show show;
    @Column(nullable=false) private String seatNumber;
    @Column(nullable=false) private String seatRow;
    @Enumerated(EnumType.STRING) @Column(nullable=false) private SeatStatus status;
}
