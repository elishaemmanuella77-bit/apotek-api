package com.example.apotekapi.kategori;

import com.example.apotekapi.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class KategoriService {

    private final KategoriObatRepository kategoriObatRepository;

    public KategoriResponse createKategori(KategoriRequest request) {
        KategoriObat kategori = KategoriObat.builder()
                .namaKategori(request.getNamaKategori())
                .deskripsi(request.getDeskripsi())
                .build();

        return toResponse(kategoriObatRepository.save(kategori));
    }

    public List<KategoriResponse> getAllKategori() {
        return kategoriObatRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public KategoriResponse getKategoriById(Long id) {
        KategoriObat kategori = findKategoriById(id);
        return toResponse(kategori);
    }

    public KategoriResponse updateKategori(Long id, KategoriRequest request) {
        KategoriObat kategori = findKategoriById(id);
        kategori.setNamaKategori(request.getNamaKategori());
        kategori.setDeskripsi(request.getDeskripsi());

        return toResponse(kategoriObatRepository.save(kategori));
    }

    public void deleteKategori(Long id) {
        KategoriObat kategori = findKategoriById(id);
        kategoriObatRepository.delete(kategori);
    }

    public KategoriObat findKategoriById(Long id) {
        return kategoriObatRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Kategori obat dengan id " + id + " tidak ditemukan"));
    }

    public KategoriResponse toResponse(KategoriObat kategori) {
        return KategoriResponse.builder()
                .id(kategori.getId())
                .namaKategori(kategori.getNamaKategori())
                .deskripsi(kategori.getDeskripsi())
                .build();
    }
}
