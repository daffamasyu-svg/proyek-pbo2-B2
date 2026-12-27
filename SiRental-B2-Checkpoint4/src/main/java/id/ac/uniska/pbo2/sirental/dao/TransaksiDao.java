package id.ac.uniska.pbo2.sirental.dao;
import id.ac.uniska.pbo2.sirental.model.TransaksiRental;
import java.time.LocalDate;
public interface TransaksiDao {
 TransaksiRental sewa(String nik,String plat,int idPetugas,LocalDate tanggal,int lama,double total);
 void kembalikan(int id,LocalDate tanggal,double denda);
 TransaksiRental cariAktif(int id);
}