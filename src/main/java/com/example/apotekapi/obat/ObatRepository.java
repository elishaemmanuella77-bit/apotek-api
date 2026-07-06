package com.example.apotekapi.obat;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ObatRepository extends JpaRepository<Obat, Long> {
    Optional<Obat> findByNamaObat(String namaObat);
}
