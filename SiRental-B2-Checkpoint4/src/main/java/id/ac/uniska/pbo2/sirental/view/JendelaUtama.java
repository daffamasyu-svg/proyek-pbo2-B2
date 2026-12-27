package id.ac.uniska.pbo2.sirental.view;
import javax.swing.*;
/** JFrame utama SiRental untuk master, transaksi, dan laporan. */
public class JendelaUtama extends JFrame{
 private final PanelKendaraan kendaraanPanel=new PanelKendaraan();private final PanelPelanggan pelangganPanel=new PanelPelanggan();private final PanelTransaksi transaksiPanel=new PanelTransaksi();private final PanelLaporan laporanPanel=new PanelLaporan();
 public JendelaUtama(String judul){super(judul);setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);JTabbedPane tab=new JTabbedPane();tab.addTab("Data Kendaraan",kendaraanPanel);tab.addTab("Data Pelanggan",pelangganPanel);tab.addTab("Transaksi",transaksiPanel);tab.addTab("Laporan",laporanPanel);setContentPane(tab);setSize(1180,700);setLocationRelativeTo(null);}
 public PanelKendaraan getKendaraanPanel(){return kendaraanPanel;}public PanelPelanggan getPelangganPanel(){return pelangganPanel;}public PanelTransaksi getTransaksiPanel(){return transaksiPanel;}public PanelLaporan getLaporanPanel(){return laporanPanel;}
}