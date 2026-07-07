package com.example.bioskopapi.config;

import com.example.bioskopapi.film.Film;
import com.example.bioskopapi.film.FilmRepository;
import com.example.bioskopapi.film.StatusFilm;
import com.example.bioskopapi.jadwal.JadwalTayang;
import com.example.bioskopapi.jadwal.JadwalTayangRepository;
import com.example.bioskopapi.user.Role;
import com.example.bioskopapi.user.User;
import com.example.bioskopapi.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final FilmRepository filmRepository;
    private final JadwalTayangRepository jadwalTayangRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        seedUsers();
        seedFilmsAndSchedules();
    }

    private void seedUsers() {
        if (!userRepository.existsByEmail("admin@bioskop.com")) {
            userRepository.save(User.builder()
                    .name("Admin Bioskop")
                    .email("admin@bioskop.com")
                    .password(passwordEncoder.encode("password123"))
                    .role(Role.ADMIN)
                    .build());
        }

        if (!userRepository.existsByEmail("kasir@bioskop.com")) {
            userRepository.save(User.builder()
                    .name("Kasir Bioskop")
                    .email("kasir@bioskop.com")
                    .password(passwordEncoder.encode("password123"))
                    .role(Role.KASIR)
                    .build());
        }
    }

    private void seedFilmsAndSchedules() {
        if (filmRepository.count() > 0) {
            return;
        }

        Film film1 = Film.builder()
                .judul("Petualangan Nusantara")
                .genre("Adventure")
                .durasiMenit(120)
                .ratingUsia("SU")
                .statusFilm(StatusFilm.TAYANG)
                .build();

        Film film2 = Film.builder()
                .judul("Misteri Studio 7")
                .genre("Thriller")
                .durasiMenit(105)
                .ratingUsia("13+")
                .statusFilm(StatusFilm.TAYANG)
                .build();

        Film film3 = Film.builder()
                .judul("Komedi Akhir Pekan")
                .genre("Comedy")
                .durasiMenit(95)
                .ratingUsia("SU")
                .statusFilm(StatusFilm.SELESAI)
                .build();

        List<Film> films = filmRepository.saveAll(List.of(film1, film2, film3));

        jadwalTayangRepository.saveAll(List.of(
                JadwalTayang.builder()
                        .film(films.get(0))
                        .tanggalTayang(LocalDate.now().plusDays(1))
                        .jamTayang(LocalTime.of(13, 30))
                        .studio("Studio 1")
                        .hargaTiket(new BigDecimal("45000"))
                        .jumlahKursi(80)
                        .build(),
                JadwalTayang.builder()
                        .film(films.get(0))
                        .tanggalTayang(LocalDate.now().plusDays(1))
                        .jamTayang(LocalTime.of(19, 0))
                        .studio("Studio 2")
                        .hargaTiket(new BigDecimal("50000"))
                        .jumlahKursi(100)
                        .build(),
                JadwalTayang.builder()
                        .film(films.get(1))
                        .tanggalTayang(LocalDate.now().plusDays(2))
                        .jamTayang(LocalTime.of(20, 15))
                        .studio("Studio 3")
                        .hargaTiket(new BigDecimal("55000"))
                        .jumlahKursi(70)
                        .build()
        ));
    }
}
