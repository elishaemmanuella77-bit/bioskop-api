package com.example.bioskopapi.film;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/films")
@RequiredArgsConstructor
public class FilmController {

    private final FilmService filmService;

    @PostMapping
    public ResponseEntity<Film> create(@Valid @RequestBody FilmRequest request) {
        return ResponseEntity.ok(filmService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<Film>> getAll() {
        return ResponseEntity.ok(filmService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Film> getById(@PathVariable Long id) {
        return ResponseEntity.ok(filmService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Film> update(@PathVariable Long id, @Valid @RequestBody FilmRequest request) {
        return ResponseEntity.ok(filmService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> delete(@PathVariable Long id) {
        filmService.delete(id);
        return ResponseEntity.ok(Map.of("message", "Film berhasil dihapus"));
    }
}
