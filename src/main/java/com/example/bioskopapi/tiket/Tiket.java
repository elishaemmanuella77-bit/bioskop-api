package com.example.bioskopapi.tiket;

import com.example.bioskopapi.customer.Customer;
import com.example.bioskopapi.jadwal.JadwalTayang;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tiket")
public class Tiket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String kodeTiket;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "jadwal_tayang_id", nullable = false)
    private JadwalTayang jadwalTayang;

    @Column(nullable = false)
    private String nomorKursi;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusTiket statusTiket;
}
