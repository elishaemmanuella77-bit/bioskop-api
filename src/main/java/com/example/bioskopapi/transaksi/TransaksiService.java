package com.example.bioskopapi.transaksi;

import com.example.bioskopapi.customer.Customer;
import com.example.bioskopapi.customer.CustomerService;
import com.example.bioskopapi.exception.BadRequestException;
import com.example.bioskopapi.exception.ResourceNotFoundException;
import com.example.bioskopapi.jadwal.JadwalTayang;
import com.example.bioskopapi.jadwal.JadwalTayangService;
import com.example.bioskopapi.tiket.StatusTiket;
import com.example.bioskopapi.tiket.Tiket;
import com.example.bioskopapi.tiket.TiketService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class TransaksiService {

    private final TransaksiRepository transaksiRepository;
    private final CustomerService customerService;
    private final JadwalTayangService jadwalTayangService;
    private final TiketService tiketService;

    @Transactional
    public Transaksi create(TransaksiRequest request) {
        Customer customer = customerService.findCustomer(request.getCustomerId());
        JadwalTayang jadwal = jadwalTayangService.findJadwal(request.getJadwalTayangId());

        validateJumlahTiket(request.getJumlahTiket(), jadwal.getJumlahKursi());
        validateNomorKursi(request);

        StatusTransaksi status = request.getStatusTransaksi() == null
                ? StatusTransaksi.BERHASIL
                : request.getStatusTransaksi();

        BigDecimal totalHarga = jadwal.getHargaTiket()
                .multiply(BigDecimal.valueOf(request.getJumlahTiket()));

        Transaksi transaksi = Transaksi.builder()
                .customer(customer)
                .jadwalTayang(jadwal)
                .jumlahTiket(request.getJumlahTiket())
                .totalHarga(totalHarga)
                .tanggalTransaksi(LocalDateTime.now())
                .metodePembayaran(request.getMetodePembayaran())
                .statusTransaksi(status)
                .build();

        Transaksi savedTransaksi = transaksiRepository.save(transaksi);

        if (status == StatusTransaksi.BERHASIL) {
            createTiketForSuccessfulTransaction(customer, jadwal, request);
            jadwal.setJumlahKursi(jadwal.getJumlahKursi() - request.getJumlahTiket());
            jadwalTayangService.save(jadwal);
        }

        return savedTransaksi;
    }

    public List<Transaksi> getAll() {
        return transaksiRepository.findAll();
    }

    public Transaksi getById(Long id) {
        return findTransaksi(id);
    }

    @Transactional
    public Transaksi update(Long id, TransaksiRequest request) {
        Transaksi transaksi = findTransaksi(id);
        Customer customer = customerService.findCustomer(request.getCustomerId());
        JadwalTayang jadwal = jadwalTayangService.findJadwal(request.getJadwalTayangId());

        validateJumlahTiket(request.getJumlahTiket(), jadwal.getJumlahKursi() + transaksi.getJumlahTiket());

        BigDecimal totalHarga = jadwal.getHargaTiket()
                .multiply(BigDecimal.valueOf(request.getJumlahTiket()));

        transaksi.setCustomer(customer);
        transaksi.setJadwalTayang(jadwal);
        transaksi.setJumlahTiket(request.getJumlahTiket());
        transaksi.setTotalHarga(totalHarga);
        transaksi.setMetodePembayaran(request.getMetodePembayaran());
        transaksi.setStatusTransaksi(request.getStatusTransaksi() == null ? transaksi.getStatusTransaksi() : request.getStatusTransaksi());

        return transaksiRepository.save(transaksi);
    }

    public void delete(Long id) {
        Transaksi transaksi = findTransaksi(id);
        transaksiRepository.delete(transaksi);
    }

    private void createTiketForSuccessfulTransaction(Customer customer, JadwalTayang jadwal, TransaksiRequest request) {
        List<String> seats = getSeatNumbers(request, jadwal);

        for (String nomorKursi : seats) {
            tiketService.validateSeatAvailable(jadwal.getId(), nomorKursi);
        }

        for (String nomorKursi : seats) {
            Tiket tiket = Tiket.builder()
                    .kodeTiket(tiketService.generateKodeTiket())
                    .customer(customer)
                    .jadwalTayang(jadwal)
                    .nomorKursi(nomorKursi)
                    .statusTiket(StatusTiket.AKTIF)
                    .build();
            tiketService.save(tiket);
        }
    }

    private List<String> getSeatNumbers(TransaksiRequest request, JadwalTayang jadwal) {
        if (request.getNomorKursi() != null && !request.getNomorKursi().isEmpty()) {
            return request.getNomorKursi();
        }

        List<String> generatedSeats = new ArrayList<>();
        int firstSeatNumber = Math.max(1, jadwal.getJumlahKursi() - request.getJumlahTiket() + 1);
        for (int i = 0; i < request.getJumlahTiket(); i++) {
            generatedSeats.add("AUTO-" + (firstSeatNumber + i));
        }
        return generatedSeats;
    }

    private void validateJumlahTiket(Integer jumlahTiket, Integer jumlahKursiTersedia) {
        if (jumlahTiket == null || jumlahTiket <= 0) {
            throw new BadRequestException("Jumlah tiket minimal 1");
        }
        if (jumlahTiket > jumlahKursiTersedia) {
            throw new BadRequestException("Jumlah tiket melebihi kursi tersedia. Kursi tersedia: " + jumlahKursiTersedia);
        }
    }

    private void validateNomorKursi(TransaksiRequest request) {
        if (request.getNomorKursi() == null || request.getNomorKursi().isEmpty()) {
            return;
        }

        if (request.getNomorKursi().size() != request.getJumlahTiket()) {
            throw new BadRequestException("Jumlah nomor kursi harus sama dengan jumlah tiket");
        }

        Set<String> uniqueSeats = new HashSet<>(request.getNomorKursi());
        if (uniqueSeats.size() != request.getNomorKursi().size()) {
            throw new BadRequestException("Nomor kursi tidak boleh duplikat dalam satu transaksi");
        }
    }

    private Transaksi findTransaksi(Long id) {
        return transaksiRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transaksi dengan id " + id + " tidak ditemukan"));
    }
}
