package com.bms.dto;
import com.bms.model.Booking;
import com.bms.model.BookingStatus;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class BookingResponse {
    private Long id;
    private String bookingRef;
    private String movieTitle;
    private String theatreName;
    private LocalDateTime showTime;
    private List<String> seatNumbers;
    private int totalSeats;
    private double totalAmount;
    private BookingStatus status;
    private LocalDateTime bookedAt;

    public static BookingResponse from(Booking b) {
        return BookingResponse.builder()
            .id(b.getId()).bookingRef(b.getBookingRef())
            .movieTitle(b.getShow().getMovie().getTitle())
            .theatreName(b.getShow().getTheatre().getName())
            .showTime(b.getShow().getShowTime())
            .seatNumbers(b.getSeatNumbers())
            .totalSeats(b.getTotalSeats()).totalAmount(b.getTotalAmount())
            .status(b.getStatus()).bookedAt(b.getBookedAt())
            .build();
    }
}
