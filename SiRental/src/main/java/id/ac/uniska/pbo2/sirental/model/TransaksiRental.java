package id.ac.uniska.pbo2.sirental.model;
import java.time.LocalDate;
public record TransaksiRental(int id, String nik, String namaPelanggan, String platNomor,
 String kendaraan, int idPetugas, LocalDate tanggalSewa, int lamaSewa, double totalBiaya,
 LocalDate tanggalKembali, double denda) {
 public boolean sudahKembali(){ return tanggalKembali != null; }
}