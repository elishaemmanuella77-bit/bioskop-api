package com.example.bioskopapi.tiket;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tiket")
@RequiredArgsConstructor
public class TiketController {

    private final TiketService tiketService;

    @PostMapping
    public ResponseEntity<Tiket> create(@Valid @RequestBody TiketRequest request) {
        return ResponseEntity.ok(tiketService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<Tiket>> getAll() {
        return ResponseEntity.ok(tiketService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tiket> getById(@PathVariable Long id) {
        return ResponseEntity.ok(tiketService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tiket> update(@PathVariable Long id, @Valid @RequestBody TiketRequest request) {
        return ResponseEntity.ok(tiketService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> delete(@PathVariable Long id) {
        tiketService.delete(id);
        return ResponseEntity.ok(Map.of("message", "Tiket berhasil dihapus"));
    }
}
