package com.example.apotekapi.kategori;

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
public class KategoriResponse {
    private Long id;
    private String namaKategori;
    private String deskripsi;
}
