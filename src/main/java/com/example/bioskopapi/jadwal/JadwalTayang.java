package com.example.bioskopapi.jadwal;

import com.example.bioskopapi.film.Film;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "jadwal_tayang")
public class JadwalTayang {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "film_id", nullable = false)
    private Film film;

    @Column(nullable = false)
    private LocalDate tanggalTayang;

    @Column(nullable = false)
    private LocalTime jamTayang;

    @Column(nullable = false)
    private String studio;

    @Column(nullable = false)
    private BigDecimal hargaTiket;

    @Column(nullable = false)
    private Integer jumlahKursi;
}
