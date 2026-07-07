package com.example.bioskopapi.tiket;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TiketRepository extends JpaRepository<Tiket, Long> {
    boolean existsByJadwalTayangIdAndNomorKursiAndStatusTiketNot(Long jadwalTayangId, String nomorKursi, StatusTiket statusTiket);

    @Query("""
            SELECT t FROM Tiket t
            WHERE LOWER(t.kodeTiket) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(t.customer.email) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(t.customer.nama) LIKE LOWER(CONCAT('%', :keyword, '%'))
            """)
    List<Tiket> searchPublic(@Param("keyword") String keyword);
}
