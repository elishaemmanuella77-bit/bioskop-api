package com.example.bioskopapi.customer;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerRequest {

    @NotBlank(message = "Nama customer wajib diisi")
    private String nama;

    @Email(message = "Email tidak valid")
    @NotBlank(message = "Email customer wajib diisi")
    private String email;

    @NotBlank(message = "No HP wajib diisi")
    private String noHp;
}
