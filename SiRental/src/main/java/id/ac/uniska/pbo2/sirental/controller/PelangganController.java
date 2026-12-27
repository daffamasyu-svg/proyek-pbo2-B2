package id.ac.uniska.pbo2.sirental.controller;
import id.ac.uniska.pbo2.sirental.dao.PelangganDao;import id.ac.uniska.pbo2.sirental.model.Pelanggan;import id.ac.uniska.pbo2.sirental.view.PanelPelanggan;import java.util.List;
/** Controller master pelanggan. */
public class PelangganController {
 private final PelangganDao dao;private final PanelPelanggan view;
 public PelangganController(PelangganDao d,PanelPelanggan v){dao=d;view=v;v.tambahButton().addActionListener(e->tambah());v.ubahButton().addActionListener(e->ubah());v.hapusButton().addActionListener(e->hapus());v.cariButton().addActionListener(e->muat());muat();}
 public void muat(){String q=view.kataKunci();List<Pelanggan>d=q.isEmpty()?dao.semua():dao.cari(q);view.tampilkanData(d);}
 private void tambah(){Pelanggan p=view.dialog("Tambah Pelanggan",null);if(p==null)return;try{dao.tambah(p);muat();view.info("Pelanggan berhasil ditambahkan.");}catch(RuntimeException e){view.error(pesan(e));}}
 private void ubah(){Pelanggan lama=view.terpilih();if(lama==null){view.error("Pilih pelanggan yang akan diubah.");return;}Pelanggan p=view.dialog("Ubah Pelanggan",lama);if(p==null)return;try{dao.ubah(p);muat();view.info("Data pelanggan berhasil diubah.");}catch(RuntimeException e){view.error(pesan(e));}}
 private void hapus(){Pelanggan p=view.terpilih();if(p==null){view.error("Pilih pelanggan yang akan dihapus.");return;}if(!view.konfirmasi("Hapus pelanggan "+p.nama()+"?"))return;try{dao.hapus(p.nik());muat();view.info("Pelanggan berhasil dihapus.");}catch(RuntimeException e){view.error(pesan(e));}}
 private String pesan(RuntimeException e){return e.getMessage()==null?"Operasi gagal. Periksa koneksi dan data.":e.getMessage();}
}
