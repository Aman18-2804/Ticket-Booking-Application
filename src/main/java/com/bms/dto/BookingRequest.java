package com.bms.dto;
import jakarta.validation.constraints.*;
import lombok.*;
import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class BookingRequest {
    @NotNull              public Long showId;
    @NotEmpty @Size(min=1) public List<String> seatNumbers;
}
