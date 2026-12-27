package id.ac.uniska.pbo2.sirental.view;

import id.ac.uniska.pbo2.sirental.model.Kendaraan;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import javax.swing.table.AbstractTableModel;

/** TableModel untuk menampilkan data kendaraan. */
public class KendaraanTableModel extends AbstractTableModel {
    private static final String[] KOLOM = {
        "Plat Nomor", "Merek", "Tipe", "Tarif per Hari", "Status"
    };
    private List<Kendaraan> data = List.of();

    public void setData(List<Kendaraan> dataBaru) {
        data = List.copyOf(dataBaru);
        fireTableDataChanged();
    }

    public Kendaraan get(int baris) {
        return data.get(baris);
    }

    @Override public int getRowCount() { return data.size(); }
    @Override public int getColumnCount() { return KOLOM.length; }
    @Override public String getColumnName(int kolom) { return KOLOM[kolom]; }

    @Override
    public Class<?> getColumnClass(int kolom) {
        return kolom == 3 ? String.class : String.class;
    }

    @Override
    public Object getValueAt(int baris, int kolom) {
        Kendaraan k = data.get(baris);
        return switch (kolom) {
            case 0 -> k.platNomor();
            case 1 -> k.merek();
            case 2 -> k.tipe();
            case 3 -> NumberFormat.getCurrencyInstance(new Locale("id", "ID"))
                    .format(k.tarifPerHari());
            default -> k.status();
        };
    }
}
