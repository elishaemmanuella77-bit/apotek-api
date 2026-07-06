package com.example.apotekapi.transaksi;

import com.example.apotekapi.obat.StatusObat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransaksiResponse {
    private Long id;
    private Long obatId;
    private String namaObat;
    private StatusObat statusObat;
    private Integer jumlah;
    private BigDecimal hargaSatuan;
    private BigDecimal totalHarga;
    private LocalDateTime tanggalTransaksi;
    private String namaPembeli;
}
