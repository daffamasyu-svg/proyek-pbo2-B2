package id.ac.uniska.pbo2.sirental.view;
import id.ac.uniska.pbo2.sirental.model.BarisLaporanRental;import java.util.*;import javax.swing.table.AbstractTableModel;
public class BarisLaporanRentalTableModel extends AbstractTableModel{
 private final String[] c={"ID","NIK","Pelanggan","Plat","Kendaraan","Tanggal Sewa","Lama (hari)","Total","Kembali","Denda"};private List<BarisLaporanRental>d=List.of();
 public void setData(List<BarisLaporanRental>x){d=List.copyOf(x);fireTableDataChanged();}public BarisLaporanRental get(int r){return d.get(r);}public int getRowCount(){return d.size();}public int getColumnCount(){return c.length;}public String getColumnName(int x){return c[x];}
 public Object getValueAt(int r,int x){var a=d.get(r);return switch(x){case 0->a.id();case 1->a.nik();case 2->a.pelanggan();case 3->a.platNomor();case 4->a.kendaraan();case 5->a.tanggalSewa();case 6->a.lamaSewa();case 7->String.format(java.util.Locale.forLanguageTag("id-ID"),"Rp%,.0f",a.totalBiaya());case 8->a.tanggalKembali()==null?"-":a.tanggalKembali();default->String.format(java.util.Locale.forLanguageTag("id-ID"),"Rp%,.0f",a.denda());};}
}