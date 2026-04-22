package com.bms.dto;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class TheatreRequest {
    @NotBlank public String name;
    @NotBlank public String location;
    @NotBlank public String city;
    @Min(1)   public int totalSeats;
}
