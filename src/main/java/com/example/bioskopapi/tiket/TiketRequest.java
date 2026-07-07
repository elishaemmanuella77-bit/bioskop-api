package com.example.bioskopapi.tiket;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TiketRequest {

    @NotNull(message = "Customer id wajib diisi")
    private Long customerId;

    @NotNull(message = "Jadwal tayang id wajib diisi")
    private Long jadwalTayangId;

    @NotBlank(message = "Nomor kursi wajib diisi")
    private String nomorKursi;

    private StatusTiket statusTiket;
}
