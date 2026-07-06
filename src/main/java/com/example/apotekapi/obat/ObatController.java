package com.example.apotekapi.obat;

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
@RequestMapping("/api/obat")
@RequiredArgsConstructor
public class ObatController {

    private final ObatService obatService;

    @PostMapping
    public ResponseEntity<ObatResponse> createObat(@Valid @RequestBody ObatRequest request) {
        return ResponseEntity.ok(obatService.createObat(request));
    }

    @GetMapping
    public ResponseEntity<List<ObatResponse>> getAllObat() {
        return ResponseEntity.ok(obatService.getAllObat());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ObatResponse> getObatById(@PathVariable Long id) {
        return ResponseEntity.ok(obatService.getObatById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ObatResponse> updateObat(
            @PathVariable Long id,
            @Valid @RequestBody ObatRequest request
    ) {
        return ResponseEntity.ok(obatService.updateObat(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteObat(@PathVariable Long id) {
        obatService.deleteObat(id);
        return ResponseEntity.ok(Map.of("message", "Obat berhasil dihapus"));
    }
}
