package com.bms.dto;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class MovieRequest {
    @NotBlank public String title;
    public String description;
    @NotBlank public String genre;
    @NotBlank public String language;
    @Min(1)   public int durationMinutes;
    @NotBlank public String rating;
    public String posterUrl;
    public double imdbRating;
}
