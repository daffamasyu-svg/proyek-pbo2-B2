package id.ac.uniska.pbo2.sirental;
import com.formdev.flatlaf.FlatLightLaf;import id.ac.uniska.pbo2.sirental.controller.*;import id.ac.uniska.pbo2.sirental.dao.jdbc.*;import id.ac.uniska.pbo2.sirental.service.TransaksiService;import id.ac.uniska.pbo2.sirental.view.*;import javax.swing.*;
public class AplikasiSiRental{
 public static void main(String[]args){FlatLightLaf.setup();SwingUtilities.invokeLater(()->{try{
 var kd=new KendaraanDaoJdbc();var pd=new PelangganDaoJdbc();var td=new TransaksiDaoJdbc();var ld=new LaporanRentalDaoJdbc();
 try(var c=id.ac.uniska.pbo2.sirental.config.Database.getConnection()){}
 JendelaUtama j=new JendelaUtama("SiRental - Sistem Rental Kendaraan");
 new KendaraanController(kd,j.getKendaraanPanel());new PelangganController(pd,j.getPelangganPanel());
 new TransaksiController(new TransaksiService(pd,kd,td),pd,kd,ld,j.getTransaksiPanel());new LaporanRentalController(ld,j.getLaporanPanel());j.setVisible(true);
 }catch(Exception e){JOptionPane.showMessageDialog(null,"Aplikasi tidak dapat dibuka: "+e.getMessage(),"Koneksi Database Gagal",JOptionPane.ERROR_MESSAGE);}});}
}