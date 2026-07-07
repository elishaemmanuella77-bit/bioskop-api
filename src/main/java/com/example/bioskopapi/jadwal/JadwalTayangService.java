package com.example.bioskopapi.jadwal;

import com.example.bioskopapi.exception.ResourceNotFoundException;
import com.example.bioskopapi.film.Film;
import com.example.bioskopapi.film.FilmService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JadwalTayangService {

    private final JadwalTayangRepository jadwalTayangRepository;
    private final FilmService filmService;

    public JadwalTayang create(JadwalTayangRequest request) {
        Film film = filmService.findFilm(request.getFilmId());

        JadwalTayang jadwal = JadwalTayang.builder()
                .film(film)
                .tanggalTayang(request.getTanggalTayang())
                .jamTayang(request.getJamTayang())
                .studio(request.getStudio())
                .hargaTiket(request.getHargaTiket())
                .jumlahKursi(request.getJumlahKursi())
                .build();

        return jadwalTayangRepository.save(jadwal);
    }

    public List<JadwalTayang> getAll() {
        return jadwalTayangRepository.findAll();
    }

    public JadwalTayang getById(Long id) {
        return findJadwal(id);
    }

    public JadwalTayang update(Long id, JadwalTayangRequest request) {
        JadwalTayang jadwal = findJadwal(id);
        Film film = filmService.findFilm(request.getFilmId());

        jadwal.setFilm(film);
        jadwal.setTanggalTayang(request.getTanggalTayang());
        jadwal.setJamTayang(request.getJamTayang());
        jadwal.setStudio(request.getStudio());
        jadwal.setHargaTiket(request.getHargaTiket());
        jadwal.setJumlahKursi(request.getJumlahKursi());

        return jadwalTayangRepository.save(jadwal);
    }

    public void delete(Long id) {
        JadwalTayang jadwal = findJadwal(id);
        jadwalTayangRepository.delete(jadwal);
    }

    public JadwalTayang save(JadwalTayang jadwalTayang) {
        return jadwalTayangRepository.save(jadwalTayang);
    }

    public JadwalTayang findJadwal(Long id) {
        return jadwalTayangRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Jadwal tayang dengan id " + id + " tidak ditemukan"));
    }
}
