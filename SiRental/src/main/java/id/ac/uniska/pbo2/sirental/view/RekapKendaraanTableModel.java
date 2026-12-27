package id.ac.uniska.pbo2.sirental.view;
import id.ac.uniska.pbo2.sirental.model.RekapKendaraan;import java.util.*;import javax.swing.table.AbstractTableModel;
public class RekapKendaraanTableModel extends AbstractTableModel{
 private final String[] c={"Plat","Kendaraan","Jumlah Transaksi","Pendapatan","Denda"};private List<RekapKendaraan>d=List.of();
 public void setData(List<RekapKendaraan>x){d=List.copyOf(x);fireTableDataChanged();}public int getRowCount(){return d.size();}public int getColumnCount(){return c.length;}public String getColumnName(int x){return c[x];}
 public Object getValueAt(int r,int x){var a=d.get(r);return switch(x){case 0->a.platNomor();case 1->a.kendaraan();case 2->a.jumlahTransaksi();case 3->String.format(java.util.Locale.forLanguageTag("id-ID"),"Rp%,.0f",a.totalPendapatan());default->String.format(java.util.Locale.forLanguageTag("id-ID"),"Rp%,.0f",a.totalDenda());};}
}