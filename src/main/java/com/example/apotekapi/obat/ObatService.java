package com.example.apotekapi.obat;

import com.example.apotekapi.exception.ResourceNotFoundException;
import com.example.apotekapi.kategori.KategoriObat;
import com.example.apotekapi.kategori.KategoriService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ObatService {

    private final ObatRepository obatRepository;
    private final KategoriService kategoriService;

    public ObatResponse createObat(ObatRequest request) {
        KategoriObat kategori = kategoriService.findKategoriById(request.getKategoriId());

        Obat obat = Obat.builder()
                .namaObat(request.getNamaObat())
                .kategori(kategori)
                .harga(request.getHarga())
                .stok(request.getStok())
                .expiredDate(request.getExpiredDate())
                .statusObat(resolveStatus(request.getStok(), request.getExpiredDate(), request.getStatusObat()))
                .build();

        return toResponse(obatRepository.save(obat));
    }

    public List<ObatResponse> getAllObat() {
        return obatRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public ObatResponse getObatById(Long id) {
        Obat obat = findObatById(id);
        return toResponse(obat);
    }

    public ObatResponse updateObat(Long id, ObatRequest request) {
        Obat obat = findObatById(id);
        KategoriObat kategori = kategoriService.findKategoriById(request.getKategoriId());

        obat.setNamaObat(request.getNamaObat());
        obat.setKategori(kategori);
        obat.setHarga(request.getHarga());
        obat.setStok(request.getStok());
        obat.setExpiredDate(request.getExpiredDate());
        obat.setStatusObat(resolveStatus(request.getStok(), request.getExpiredDate(), request.getStatusObat()));

        return toResponse(obatRepository.save(obat));
    }

    public void deleteObat(Long id) {
        Obat obat = findObatById(id);
        obatRepository.delete(obat);
    }

    public Obat findObatById(Long id) {
        return obatRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Obat dengan id " + id + " tidak ditemukan"));
    }

    public ObatResponse toResponse(Obat obat) {
        return ObatResponse.builder()
                .id(obat.getId())
                .namaObat(obat.getNamaObat())
                .kategori(kategoriService.toResponse(obat.getKategori()))
                .harga(obat.getHarga())
                .stok(obat.getStok())
                .expiredDate(obat.getExpiredDate())
                .statusObat(obat.getStatusObat())
                .build();
    }

    public StatusObat resolveStatus(Integer stok, LocalDate expiredDate, StatusObat requestedStatus) {
        if (stok != null && stok == 0) {
            return StatusObat.HABIS;
        }

        if (expiredDate != null && expiredDate.isBefore(LocalDate.now())) {
            return StatusObat.EXPIRED;
        }

        return requestedStatus != null ? requestedStatus : StatusObat.TERSEDIA;
    }
}
