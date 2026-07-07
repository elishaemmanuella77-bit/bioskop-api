package com.example.bioskopapi.jadwal;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/jadwal")
@RequiredArgsConstructor
public class JadwalTayangController {

    private final JadwalTayangService jadwalTayangService;

    @PostMapping
    public ResponseEntity<JadwalTayang> create(@Valid @RequestBody JadwalTayangRequest request) {
        return ResponseEntity.ok(jadwalTayangService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<JadwalTayang>> getAll() {
        return ResponseEntity.ok(jadwalTayangService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<JadwalTayang> getById(@PathVariable Long id) {
        return ResponseEntity.ok(jadwalTayangService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<JadwalTayang> update(@PathVariable Long id, @Valid @RequestBody JadwalTayangRequest request) {
        return ResponseEntity.ok(jadwalTayangService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> delete(@PathVariable Long id) {
        jadwalTayangService.delete(id);
        return ResponseEntity.ok(Map.of("message", "Jadwal tayang berhasil dihapus"));
    }
}
