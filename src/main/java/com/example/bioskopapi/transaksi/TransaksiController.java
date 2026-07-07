package com.example.bioskopapi.transaksi;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/transaksi")
@RequiredArgsConstructor
public class TransaksiController {

    private final TransaksiService transaksiService;

    @PostMapping
    public ResponseEntity<Transaksi> create(@Valid @RequestBody TransaksiRequest request) {
        return ResponseEntity.ok(transaksiService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<Transaksi>> getAll() {
        return ResponseEntity.ok(transaksiService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Transaksi> getById(@PathVariable Long id) {
        return ResponseEntity.ok(transaksiService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Transaksi> update(@PathVariable Long id, @Valid @RequestBody TransaksiRequest request) {
        return ResponseEntity.ok(transaksiService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> delete(@PathVariable Long id) {
        transaksiService.delete(id);
        return ResponseEntity.ok(Map.of("message", "Transaksi berhasil dihapus"));
    }
}
