package com.bms.dto;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDateTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class ShowRequest {
    @NotNull public Long movieId;
    @NotNull public Long theatreId;
    @NotNull public LocalDateTime showTime;
    @Min(1)  public double ticketPrice;
    @Min(1)  public int totalSeats;
}
