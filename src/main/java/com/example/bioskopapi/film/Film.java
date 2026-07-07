package com.example.bioskopapi.film;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "films")
public class Film {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String judul;

    @Column(nullable = false)
    private String genre;

    @Column(nullable = false)
    private Integer durasiMenit;

    @Column(nullable = false)
    private String ratingUsia;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusFilm statusFilm;
}
