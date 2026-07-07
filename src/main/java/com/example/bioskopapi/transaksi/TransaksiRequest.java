package com.example.bioskopapi.transaksi;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransaksiRequest {

    @NotNull(message = "Customer id wajib diisi")
    private Long customerId;

    @NotNull(message = "Jadwal tayang id wajib diisi")
    private Long jadwalTayangId;

    @NotNull(message = "Jumlah tiket wajib diisi")
    @Min(value = 1, message = "Jumlah tiket minimal 1")
    private Integer jumlahTiket;

    private List<String> nomorKursi;

    @NotNull(message = "Metode pembayaran wajib diisi")
    private MetodePembayaran metodePembayaran;

    private StatusTransaksi statusTransaksi;
}
