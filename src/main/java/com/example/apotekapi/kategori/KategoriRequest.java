package com.example.apotekapi.kategori;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class KategoriRequest {

    @NotBlank(message = "Nama kategori wajib diisi")
    private String namaKategori;

    private String deskripsi;
}
