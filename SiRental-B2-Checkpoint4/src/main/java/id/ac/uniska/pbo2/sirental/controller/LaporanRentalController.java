package id.ac.uniska.pbo2.sirental.controller;
import id.ac.uniska.pbo2.sirental.dao.LaporanRentalDao;import id.ac.uniska.pbo2.sirental.util.EksporCsv;import id.ac.uniska.pbo2.sirental.view.PanelLaporan;import java.nio.file.Path;import java.time.LocalDate;import java.util.*;
public class LaporanRentalController{
 private final LaporanRentalDao dao;private final PanelLaporan view;
 public LaporanRentalController(LaporanRentalDao d,PanelLaporan v){dao=d;view=v;view.tampil().addActionListener(e->muat());view.csv().addActionListener(e->ekspor());view.cetak().addActionListener(e->cetak());muat();}
 private void muat(){try{LocalDate a=LocalDate.parse(view.dari()),b=LocalDate.parse(view.sampai());if(a.isAfter(b))throw new IllegalArgumentException("Tanggal awal tidak boleh melewati tanggal akhir.");String st=view.status();var d=dao.daftar(a,b,"Semua".equals(st)?null:st);var r=dao.ringkasan(a,b);view.data(d,r);view.ringkasan(d.size()+" transaksi | "+r.size()+" kendaraan pada ringkasan");}catch(Exception e){view.error("Filter/laporan tidak valid: "+e.getMessage());}}
 private void ekspor(){var f=view.pilihCsv();if(f==null)return;try{EksporCsv.tulis(view.modelAktif(),f.toPath());view.info("CSV berhasil diekspor: "+f.getName());}catch(Exception e){view.error("Ekspor gagal: "+e.getMessage());}}
 private void cetak(){try{view.cetakTabel();}catch(Exception e){view.error("Cetak gagal: "+e.getMessage());}}
}