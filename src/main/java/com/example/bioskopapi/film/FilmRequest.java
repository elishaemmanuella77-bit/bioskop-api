package com.example.bioskopapi.film;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FilmRequest {

    @NotBlank(message = "Judul wajib diisi")
    private String judul;

    @NotBlank(message = "Genre wajib diisi")
    private String genre;

    @NotNull(message = "Durasi wajib diisi")
    @Min(value = 1, message = "Durasi minimal 1 menit")
    private Integer durasiMenit;

    @NotBlank(message = "Rating usia wajib diisi")
    private String ratingUsia;

    @NotNull(message = "Status film wajib diisi")
    private StatusFilm statusFilm;
}
