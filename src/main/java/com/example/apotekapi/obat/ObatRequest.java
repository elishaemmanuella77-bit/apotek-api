package com.example.apotekapi.obat;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class ObatRequest {

    @NotBlank(message = "Nama obat wajib diisi")
    private String namaObat;

    @NotNull(message = "Kategori wajib diisi")
    private Long kategoriId;

    @NotNull(message = "Harga wajib diisi")
    @DecimalMin(value = "0.0", inclusive = false, message = "Harga harus lebih dari 0")
    private BigDecimal harga;

    @NotNull(message = "Stok wajib diisi")
    @Min(value = 0, message = "Stok tidak boleh kurang dari 0")
    private Integer stok;

    @NotNull(message = "Expired date wajib diisi")
    private LocalDate expiredDate;

    private StatusObat statusObat;
}
