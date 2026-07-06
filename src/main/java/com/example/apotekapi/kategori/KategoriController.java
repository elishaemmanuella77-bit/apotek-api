package com.example.apotekapi.kategori;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/kategori")
@RequiredArgsConstructor
public class KategoriController {

    private final KategoriService kategoriService;

    @PostMapping
    public ResponseEntity<KategoriResponse> createKategori(@Valid @RequestBody KategoriRequest request) {
        return ResponseEntity.ok(kategoriService.createKategori(request));
    }

    @GetMapping
    public ResponseEntity<List<KategoriResponse>> getAllKategori() {
        return ResponseEntity.ok(kategoriService.getAllKategori());
    }

    @GetMapping("/{id}")
    public ResponseEntity<KategoriResponse> getKategoriById(@PathVariable Long id) {
        return ResponseEntity.ok(kategoriService.getKategoriById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<KategoriResponse> updateKategori(
            @PathVariable Long id,
            @Valid @RequestBody KategoriRequest request
    ) {
        return ResponseEntity.ok(kategoriService.updateKategori(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteKategori(@PathVariable Long id) {
        kategoriService.deleteKategori(id);
        return ResponseEntity.ok(Map.of("message", "Kategori obat berhasil dihapus"));
    }
}
