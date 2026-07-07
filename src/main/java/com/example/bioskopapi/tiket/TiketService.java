package com.example.bioskopapi.tiket;

import com.example.bioskopapi.customer.Customer;
import com.example.bioskopapi.customer.CustomerService;
import com.example.bioskopapi.exception.BadRequestException;
import com.example.bioskopapi.exception.ResourceNotFoundException;
import com.example.bioskopapi.jadwal.JadwalTayang;
import com.example.bioskopapi.jadwal.JadwalTayangService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TiketService {

    private final TiketRepository tiketRepository;
    private final CustomerService customerService;
    private final JadwalTayangService jadwalTayangService;

    @Transactional
    public Tiket create(TiketRequest request) {
        Customer customer = customerService.findCustomer(request.getCustomerId());
        JadwalTayang jadwal = jadwalTayangService.findJadwal(request.getJadwalTayangId());

        if (jadwal.getJumlahKursi() <= 0) {
            throw new BadRequestException("Kursi untuk jadwal ini sudah habis");
        }

        validateSeatAvailable(jadwal.getId(), request.getNomorKursi());

        Tiket tiket = Tiket.builder()
                .kodeTiket(generateKodeTiket())
                .customer(customer)
                .jadwalTayang(jadwal)
                .nomorKursi(request.getNomorKursi())
                .statusTiket(request.getStatusTiket() == null ? StatusTiket.AKTIF : request.getStatusTiket())
                .build();

        if (tiket.getStatusTiket() == StatusTiket.AKTIF) {
            jadwal.setJumlahKursi(jadwal.getJumlahKursi() - 1);
            jadwalTayangService.save(jadwal);
        }

        return tiketRepository.save(tiket);
    }

    public List<Tiket> getAll() {
        return tiketRepository.findAll();
    }

    public List<Tiket> searchPublic(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            throw new BadRequestException("Email customer atau kode tiket wajib diisi");
        }
        return tiketRepository.searchPublic(keyword.trim());
    }

    public Tiket getById(Long id) {
        return findTiket(id);
    }

    @Transactional
    public Tiket update(Long id, TiketRequest request) {
        Tiket tiket = findTiket(id);
        Customer customer = customerService.findCustomer(request.getCustomerId());
        JadwalTayang jadwal = jadwalTayangService.findJadwal(request.getJadwalTayangId());

        if (!tiket.getNomorKursi().equals(request.getNomorKursi()) || !tiket.getJadwalTayang().getId().equals(jadwal.getId())) {
            validateSeatAvailable(jadwal.getId(), request.getNomorKursi());
        }

        tiket.setCustomer(customer);
        tiket.setJadwalTayang(jadwal);
        tiket.setNomorKursi(request.getNomorKursi());
        tiket.setStatusTiket(request.getStatusTiket() == null ? tiket.getStatusTiket() : request.getStatusTiket());

        return tiketRepository.save(tiket);
    }

    public void delete(Long id) {
        Tiket tiket = findTiket(id);
        tiketRepository.delete(tiket);
    }

    public Tiket save(Tiket tiket) {
        return tiketRepository.save(tiket);
    }

    public String generateKodeTiket() {
        return "TKT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    public void validateSeatAvailable(Long jadwalId, String nomorKursi) {
        boolean seatUsed = tiketRepository.existsByJadwalTayangIdAndNomorKursiAndStatusTiketNot(
                jadwalId,
                nomorKursi,
                StatusTiket.DIBATALKAN
        );
        if (seatUsed) {
            throw new BadRequestException("Nomor kursi " + nomorKursi + " sudah digunakan pada jadwal ini");
        }
    }

    public Tiket findTiket(Long id) {
        return tiketRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tiket dengan id " + id + " tidak ditemukan"));
    }
}
