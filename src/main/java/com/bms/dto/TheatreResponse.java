package com.bms.dto;
import com.bms.model.Theatre;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class TheatreResponse {
    private Long id;
    private String name;
    private String location;
    private String city;
    private int totalSeats;

    public static TheatreResponse from(Theatre t) {
        return TheatreResponse.builder()
            .id(t.getId()).name(t.getName()).location(t.getLocation())
            .city(t.getCity()).totalSeats(t.getTotalSeats()).build();
    }
}
