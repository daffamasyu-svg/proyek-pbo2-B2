package id.ac.uniska.pbo2.sirental;
import com.formdev.flatlaf.FlatLightLaf;import id.ac.uniska.pbo2.sirental.controller.*;import id.ac.uniska.pbo2.sirental.dao.*;import id.ac.uniska.pbo2.sirental.dao.jdbc.*;import id.ac.uniska.pbo2.sirental.view.*;import javax.swing.*;
/** Titik awal aplikasi SiRental P12: kedua master menggunakan DAO JDBC. */
public class AplikasiSiRental {
 public static void main(String[] args){FlatLightLaf.setup();SwingUtilities.invokeLater(()->{try{
  KendaraanDao kendaraanDao=new KendaraanDaoJdbc();PelangganDao pelangganDao=new PelangganDaoJdbc();
  // Uji koneksi saat aplikasi mulai agar kesalahan konfigurasi diketahui dengan jelas.
  try(var c=id.ac.uniska.pbo2.sirental.config.Database.getConnection()){ }
  JendelaUtama j=new JendelaUtama("SiRental - Master Data");new KendaraanController(kendaraanDao,j.getKendaraanPanel());new PelangganController(pelangganDao,j.getPelangganPanel());j.setVisible(true);
 }catch(Exception e){JOptionPane.showMessageDialog(null,"Aplikasi tidak dapat dibuka. "+(e.getMessage()==null?"Periksa konfigurasi MySQL.":e.getMessage()),"Koneksi Database Gagal",JOptionPane.ERROR_MESSAGE);}});}
}
