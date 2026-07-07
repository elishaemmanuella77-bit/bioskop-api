package com.example.bioskopapi.tiket;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/public/tiket")
@RequiredArgsConstructor
public class PublicTiketController {

    private final TiketService tiketService;

    @GetMapping("/search")
    public ResponseEntity<List<Tiket>> searchPublic(@RequestParam String keyword) {
        return ResponseEntity.ok(tiketService.searchPublic(keyword));
    }
}
