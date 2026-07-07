package com.example.bioskopapi.jadwal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JadwalTayangRequest {

    @NotNull(message = "Film id wajib diisi")
    private Long filmId;

    @NotNull(message = "Tanggal tayang wajib diisi")
    private LocalDate tanggalTayang;

    @NotNull(message = "Jam tayang wajib diisi")
    private LocalTime jamTayang;

    @NotBlank(message = "Studio wajib diisi")
    private String studio;

    @NotNull(message = "Harga tiket wajib diisi")
    @DecimalMin(value = "0.0", inclusive = false, message = "Harga tiket harus lebih dari 0")
    private BigDecimal hargaTiket;

    @NotNull(message = "Jumlah kursi wajib diisi")
    @Min(value = 1, message = "Jumlah kursi minimal 1")
    private Integer jumlahKursi;
}
