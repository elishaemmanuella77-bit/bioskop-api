package com.example.bioskopapi.transaksi;

import com.example.bioskopapi.customer.Customer;
import com.example.bioskopapi.jadwal.JadwalTayang;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "transaksi")
public class Transaksi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "jadwal_tayang_id", nullable = false)
    private JadwalTayang jadwalTayang;

    @Column(nullable = false)
    private Integer jumlahTiket;

    @Column(nullable = false)
    private BigDecimal totalHarga;

    @Column(nullable = false)
    private LocalDateTime tanggalTransaksi;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MetodePembayaran metodePembayaran;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusTransaksi statusTransaksi;
}
