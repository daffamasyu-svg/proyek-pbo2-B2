package id.ac.uniska.pbo2.sirental.controller;

import id.ac.uniska.pbo2.sirental.dao.KendaraanDao;
import id.ac.uniska.pbo2.sirental.model.Kendaraan;
import id.ac.uniska.pbo2.sirental.view.PanelKendaraan;
import java.util.List;

/** Menghubungkan PanelKendaraan (view) dengan KendaraanDao (model). */
public class KendaraanController {
    private final KendaraanDao dao;
    private final PanelKendaraan view;

    public KendaraanController(KendaraanDao dao, PanelKendaraan view) {
        this.dao = dao;
        this.view = view;
        view.getTambahButton().addActionListener(e -> tambah());
        view.getUbahButton().addActionListener(e -> ubah());
        view.getHapusButton().addActionListener(e -> hapus());
        view.getCariButton().addActionListener(e -> muatData());
        view.getCariField().addActionListener(e -> muatData());
        muatData();
    }

    public void muatData() {
        String kata = view.getKataKunci();
        List<Kendaraan> data = kata.isEmpty() ? dao.semua() : dao.cari(kata);
        view.tampilkanData(data);
    }

    private void tambah() {
        Kendaraan isian = null;
        while (true) {
            isian = view.tampilkanDialog("Tambah Kendaraan", isian);
            if (isian == null) return;
            if (dao.cariPlatNomor(isian.platNomor()) == null) break;
            view.tampilkanKesalahan("Plat nomor " + isian.platNomor() + " sudah terdaftar.");
        }
        try {
            dao.tambah(isian);
            muatData();
            view.tampilkanInfo("Kendaraan " + isian.platNomor() + " berhasil ditambahkan.");
        } catch (RuntimeException e) {
            view.tampilkanKesalahan(e.getMessage());
        }
    }

    private void ubah() {
        Kendaraan lama = view.getKendaraanTerpilih();
        if (lama == null) return;
        Kendaraan isian = view.tampilkanDialog("Ubah Kendaraan", lama);
        if (isian == null) return;
        try {
            dao.ubah(isian);
            muatData();
            view.tampilkanInfo("Kendaraan " + isian.platNomor() + " berhasil diubah.");
        } catch (RuntimeException e) {
            view.tampilkanKesalahan(e.getMessage());
        }
    }

    private void hapus() {
        Kendaraan kendaraan = view.getKendaraanTerpilih();
        if (kendaraan == null) return;
        if (!view.konfirmasi("Hapus kendaraan " + kendaraan.platNomor() + "?")) return;
        try {
            dao.hapus(kendaraan.platNomor());
            muatData();
            view.tampilkanInfo("Kendaraan " + kendaraan.platNomor() + " berhasil dihapus.");
        } catch (RuntimeException e) {
            view.tampilkanKesalahan(e.getMessage());
        }
    }
}
