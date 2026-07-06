package com.example.apotekapi.transaksi;

import com.example.apotekapi.exception.BadRequestException;
import com.example.apotekapi.exception.ResourceNotFoundException;
import com.example.apotekapi.obat.Obat;
import com.example.apotekapi.obat.ObatRepository;
import com.example.apotekapi.obat.ObatService;
import com.example.apotekapi.obat.StatusObat;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransaksiService {

    private final TransaksiRepository transaksiRepository;
    private final ObatRepository obatRepository;
    private final ObatService obatService;

    @Transactional
    public TransaksiResponse createTransaksi(TransaksiRequest request) {
        Obat obat = obatService.findObatById(request.getObatId());

        if (obat.getStatusObat() == StatusObat.EXPIRED) {
            throw new BadRequestException("Obat sudah expired dan tidak bisa dijual");
        }

        if (obat.getStatusObat() == StatusObat.HABIS) {
            throw new BadRequestException("Obat habis dan tidak bisa dijual");
        }

        if (obat.getStok() < request.getJumlah()) {
            throw new BadRequestException("Stok obat tidak cukup. Stok tersedia: " + obat.getStok());
        }

        int stokBaru = obat.getStok() - request.getJumlah();
        obat.setStok(stokBaru);
        obat.setStatusObat(obatService.resolveStatus(stokBaru, obat.getExpiredDate(), StatusObat.TERSEDIA));
        obatRepository.save(obat);

        BigDecimal totalHarga = obat.getHarga().multiply(BigDecimal.valueOf(request.getJumlah()));

        Transaksi transaksi = Transaksi.builder()
                .obat(obat)
                .jumlah(request.getJumlah())
                .totalHarga(totalHarga)
                .tanggalTransaksi(LocalDateTime.now())
                .namaPembeli(request.getNamaPembeli())
                .build();

        return toResponse(transaksiRepository.save(transaksi));
    }

    public List<TransaksiResponse> getAllTransaksi() {
        return transaksiRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public TransaksiResponse getTransaksiById(Long id) {
        Transaksi transaksi = findTransaksiById(id);
        return toResponse(transaksi);
    }

    public void deleteTransaksi(Long id) {
        Transaksi transaksi = findTransaksiById(id);
        transaksiRepository.delete(transaksi);
    }

    private Transaksi findTransaksiById(Long id) {
        return transaksiRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transaksi dengan id " + id + " tidak ditemukan"));
    }

    private TransaksiResponse toResponse(Transaksi transaksi) {
        return TransaksiResponse.builder()
                .id(transaksi.getId())
                .obatId(transaksi.getObat().getId())
                .namaObat(transaksi.getObat().getNamaObat())
                .statusObat(transaksi.getObat().getStatusObat())
                .jumlah(transaksi.getJumlah())
                .hargaSatuan(transaksi.getObat().getHarga())
                .totalHarga(transaksi.getTotalHarga())
                .tanggalTransaksi(transaksi.getTanggalTransaksi())
                .namaPembeli(transaksi.getNamaPembeli())
                .build();
    }
}
