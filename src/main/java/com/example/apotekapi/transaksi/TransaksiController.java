package com.example.apotekapi.transaksi;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/transaksi")
@RequiredArgsConstructor
public class TransaksiController {

    private final TransaksiService transaksiService;

    @PostMapping
    public ResponseEntity<TransaksiResponse> createTransaksi(@Valid @RequestBody TransaksiRequest request) {
        return ResponseEntity.ok(transaksiService.createTransaksi(request));
    }

    @GetMapping
    public ResponseEntity<List<TransaksiResponse>> getAllTransaksi() {
        return ResponseEntity.ok(transaksiService.getAllTransaksi());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransaksiResponse> getTransaksiById(@PathVariable Long id) {
        return ResponseEntity.ok(transaksiService.getTransaksiById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteTransaksi(@PathVariable Long id) {
        transaksiService.deleteTransaksi(id);
        return ResponseEntity.ok(Map.of("message", "Transaksi berhasil dihapus"));
    }
}
