package com.example.apotekapi.config;

import com.example.apotekapi.kategori.KategoriObat;
import com.example.apotekapi.kategori.KategoriObatRepository;
import com.example.apotekapi.obat.Obat;
import com.example.apotekapi.obat.ObatRepository;
import com.example.apotekapi.obat.StatusObat;
import com.example.apotekapi.transaksi.Transaksi;
import com.example.apotekapi.transaksi.TransaksiRepository;
import com.example.apotekapi.user.Role;
import com.example.apotekapi.user.User;
import com.example.apotekapi.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Configuration
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final KategoriObatRepository kategoriObatRepository;
    private final ObatRepository obatRepository;
    private final TransaksiRepository transaksiRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(String... args) {
        seedUsers();
        seedKategori();
        seedObat();
        seedTransaksi();
    }

    private void seedUsers() {
        if (userRepository.count() > 0) {
            return;
        }

        List<User> users = List.of(
                User.builder()
                        .nama("Admin Apotek")
                        .email("admin@apotek.com")
                        .password(passwordEncoder.encode("password123"))
                        .role(Role.ADMIN)
                        .build(),
                User.builder()
                        .nama("Apoteker Apotek")
                        .email("apoteker@apotek.com")
                        .password(passwordEncoder.encode("password123"))
                        .role(Role.APOTEKER)
                        .build(),
                User.builder()
                        .nama("Kasir Apotek")
                        .email("kasir@apotek.com")
                        .password(passwordEncoder.encode("password123"))
                        .role(Role.KASIR)
                        .build()
        );

        userRepository.saveAll(users);
    }

    private void seedKategori() {
        if (kategoriObatRepository.count() > 0) {
            return;
        }

        List<KategoriObat> kategoriList = List.of(
                KategoriObat.builder()
                        .namaKategori("Analgesik")
                        .deskripsi("Obat untuk meredakan nyeri dan demam")
                        .build(),
                KategoriObat.builder()
                        .namaKategori("Antibiotik")
                        .deskripsi("Obat untuk membantu menangani infeksi bakteri")
                        .build(),
                KategoriObat.builder()
                        .namaKategori("Vitamin")
                        .deskripsi("Suplemen untuk membantu menjaga daya tahan tubuh")
                        .build()
        );

        kategoriObatRepository.saveAll(kategoriList);
    }

    private void seedObat() {
        if (obatRepository.count() > 0) {
            return;
        }

        KategoriObat analgesik = kategoriObatRepository.findAll().stream()
                .filter(kategori -> kategori.getNamaKategori().equalsIgnoreCase("Analgesik"))
                .findFirst()
                .orElseThrow();

        KategoriObat antibiotik = kategoriObatRepository.findAll().stream()
                .filter(kategori -> kategori.getNamaKategori().equalsIgnoreCase("Antibiotik"))
                .findFirst()
                .orElseThrow();

        KategoriObat vitamin = kategoriObatRepository.findAll().stream()
                .filter(kategori -> kategori.getNamaKategori().equalsIgnoreCase("Vitamin"))
                .findFirst()
                .orElseThrow();

        List<Obat> obatList = List.of(
                Obat.builder()
                        .namaObat("Paracetamol 500mg")
                        .kategori(analgesik)
                        .harga(new BigDecimal("5000"))
                        .stok(50)
                        .expiredDate(LocalDate.now().plusYears(1))
                        .statusObat(StatusObat.TERSEDIA)
                        .build(),
                Obat.builder()
                        .namaObat("Ibuprofen 200mg")
                        .kategori(analgesik)
                        .harga(new BigDecimal("8000"))
                        .stok(40)
                        .expiredDate(LocalDate.now().plusYears(1))
                        .statusObat(StatusObat.TERSEDIA)
                        .build(),
                Obat.builder()
                        .namaObat("Amoxicillin 500mg")
                        .kategori(antibiotik)
                        .harga(new BigDecimal("12000"))
                        .stok(30)
                        .expiredDate(LocalDate.now().plusMonths(8))
                        .statusObat(StatusObat.TERSEDIA)
                        .build(),
                Obat.builder()
                        .namaObat("Cefixime 100mg")
                        .kategori(antibiotik)
                        .harga(new BigDecimal("18000"))
                        .stok(20)
                        .expiredDate(LocalDate.now().plusMonths(10))
                        .statusObat(StatusObat.TERSEDIA)
                        .build(),
                Obat.builder()
                        .namaObat("Vitamin C 500mg")
                        .kategori(vitamin)
                        .harga(new BigDecimal("7000"))
                        .stok(100)
                        .expiredDate(LocalDate.now().plusYears(2))
                        .statusObat(StatusObat.TERSEDIA)
                        .build(),
                Obat.builder()
                        .namaObat("Vitamin D3")
                        .kategori(vitamin)
                        .harga(new BigDecimal("9000"))
                        .stok(0)
                        .expiredDate(LocalDate.now().plusYears(2))
                        .statusObat(StatusObat.HABIS)
                        .build()
        );

        obatRepository.saveAll(obatList);
    }

    private void seedTransaksi() {
        if (transaksiRepository.count() > 0) {
            return;
        }

        createDummyTransaksi("Paracetamol 500mg", 2, "Budi Santoso");
        createDummyTransaksi("Vitamin C 500mg", 3, "Siti Aminah");
    }

    private void createDummyTransaksi(String namaObat, int jumlah, String namaPembeli) {
        Obat obat = obatRepository.findByNamaObat(namaObat).orElseThrow();

        if (obat.getStok() < jumlah) {
            return;
        }

        obat.setStok(obat.getStok() - jumlah);
        if (obat.getStok() == 0) {
            obat.setStatusObat(StatusObat.HABIS);
        }
        obatRepository.save(obat);

        Transaksi transaksi = Transaksi.builder()
                .obat(obat)
                .jumlah(jumlah)
                .totalHarga(obat.getHarga().multiply(BigDecimal.valueOf(jumlah)))
                .tanggalTransaksi(LocalDateTime.now())
                .namaPembeli(namaPembeli)
                .build();

        transaksiRepository.save(transaksi);
    }
}
