package com.example.apotekapi.transaksi;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class TransaksiRequest {

    @NotNull(message = "Obat wajib diisi")
    private Long obatId;

    @NotNull(message = "Jumlah wajib diisi")
    @Min(value = 1, message = "Jumlah minimal 1")
    private Integer jumlah;

    @NotBlank(message = "Nama pembeli wajib diisi")
    private String namaPembeli;
}
