package com.example.bioskopapi.transaksi;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/public/transaksi")
@RequiredArgsConstructor
public class PublicTransaksiController {

    private final TransaksiService transaksiService;

    @PostMapping
    public ResponseEntity<Transaksi> createPublicPurchase(@Valid @RequestBody TransaksiRequest request) {
        request.setStatusTransaksi(StatusTransaksi.BERHASIL);
        return ResponseEntity.ok(transaksiService.create(request));
    }
}
