package com.bms.model;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity @Table(name="theatres")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Theatre {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false) private String name;
    @Column(nullable=false) private String location;
    @Column(nullable=false) private String city;
    @Column(nullable=false) private int totalSeats;
    @OneToMany(mappedBy="theatre", cascade=CascadeType.ALL) private List<Show> shows;
}
