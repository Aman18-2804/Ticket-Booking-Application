package com.bms.dto;
import com.bms.model.Seat;
import com.bms.model.SeatStatus;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class SeatResponse {
    private Long id;
    private String seatNumber;
    private String row;
    private SeatStatus status;

    public static SeatResponse from(Seat s) {
        return SeatResponse.builder()
            .id(s.getId()).seatNumber(s.getSeatNumber())
            .row(s.getSeatRow()).status(s.getStatus()).build();
    }
}
