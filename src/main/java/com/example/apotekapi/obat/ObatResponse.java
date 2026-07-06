package com.example.apotekapi.obat;

import com.example.apotekapi.kategori.KategoriResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ObatResponse {
    private Long id;
    private String namaObat;
    private KategoriResponse kategori;
    private BigDecimal harga;
    private Integer stok;
    private LocalDate expiredDate;
    private StatusObat statusObat;
}
