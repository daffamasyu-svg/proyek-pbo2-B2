package id.ac.uniska.pbo2.sirental.view;
import javax.swing.*;
/** JFrame utama dengan dua halaman master. */
public class JendelaUtama extends JFrame {
 private final PanelKendaraan kendaraanPanel=new PanelKendaraan();private final PanelPelanggan pelangganPanel=new PanelPelanggan();
 public JendelaUtama(String judul){setTitle(judul);setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);JTabbedPane tab=new JTabbedPane();tab.addTab("Data Kendaraan",kendaraanPanel);tab.addTab("Data Pelanggan",pelangganPanel);setContentPane(tab);setSize(980,560);setLocationRelativeTo(null);}
 public PanelKendaraan getKendaraanPanel(){return kendaraanPanel;}public PanelPelanggan getPelangganPanel(){return pelangganPanel;}
}
