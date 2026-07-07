package com.example.bioskopapi.film;

import com.example.bioskopapi.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FilmService {

    private final FilmRepository filmRepository;

    public Film create(FilmRequest request) {
        Film film = Film.builder()
                .judul(request.getJudul())
                .genre(request.getGenre())
                .durasiMenit(request.getDurasiMenit())
                .ratingUsia(request.getRatingUsia())
                .statusFilm(request.getStatusFilm())
                .build();
        return filmRepository.save(film);
    }

    public List<Film> getAll() {
        return filmRepository.findAll();
    }

    public Film getById(Long id) {
        return findFilm(id);
    }

    public Film update(Long id, FilmRequest request) {
        Film film = findFilm(id);
        film.setJudul(request.getJudul());
        film.setGenre(request.getGenre());
        film.setDurasiMenit(request.getDurasiMenit());
        film.setRatingUsia(request.getRatingUsia());
        film.setStatusFilm(request.getStatusFilm());
        return filmRepository.save(film);
    }

    public void delete(Long id) {
        Film film = findFilm(id);
        filmRepository.delete(film);
    }

    public Film findFilm(Long id) {
        return filmRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Film dengan id " + id + " tidak ditemukan"));
    }
}
