package id.ac.uniska.pbo2.sirental.view;

import id.ac.uniska.pbo2.sirental.model.Pelanggan;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;

/** Panel master pelanggan. Tampilan dirancang melalui NetBeans GUI Builder. */
public class PanelPelanggan extends javax.swing.JPanel {
    private final PelangganTableModel model = new PelangganTableModel();

    public PanelPelanggan() {
        initComponents();
        cariField.putClientProperty("JTextField.placeholderText", "Cari NIK, nama, atau nomor telepon...");
        pelangganTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        pelangganTable.setAutoCreateRowSorter(true);
        pelangganTable.getSelectionModel().addListSelectionListener(e -> perbaruiTombol());
        perbaruiTombol();
    }

    public JButton tambahButton() { return tambahButton; }
    public JButton ubahButton() { return ubahButton; }
    public JButton hapusButton() { return hapusButton; }
    public JButton cariButton() { return cariButton; }
    public String kataKunci() { return cariField.getText().trim(); }

    public void tampilkanData(List<Pelanggan> data) {
        model.setData(data);
        pelangganTable.clearSelection();
        statusLabel.setText("Menampilkan " + data.size() + " Pelanggan");
        perbaruiTombol();
    }

    public Pelanggan terpilih() {
        int baris = pelangganTable.getSelectedRow();
        return baris < 0 ? null : model.get(pelangganTable.convertRowIndexToModel(baris));
    }

    public Pelanggan dialog(String judul, Pelanggan awal) {
        return new DialogPelanggan(SwingUtilities.getWindowAncestor(this), judul, awal).tampilkan();
    }

    public boolean konfirmasi(String pesan) {
        return JOptionPane.showConfirmDialog(this, pesan, "Konfirmasi",
                JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE) == JOptionPane.YES_OPTION;
    }
    public void info(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Informasi", JOptionPane.INFORMATION_MESSAGE);
    }
    public void error(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Tidak Dapat Diproses", JOptionPane.ERROR_MESSAGE);
    }

    private void perbaruiTombol() {
        boolean adaPilihan = pelangganTable.getSelectedRow() >= 0;
        ubahButton.setEnabled(adaPilihan);
        hapusButton.setEnabled(adaPilihan);
    }

    @SuppressWarnings("unchecked")
    //GEN-BEGIN:initComponents
    private void initComponents() {
        atasPanel = new javax.swing.JPanel();
        tombolPanel = new javax.swing.JPanel();
        tambahButton = new javax.swing.JButton("Tambah");
        ubahButton = new javax.swing.JButton("Ubah");
        hapusButton = new javax.swing.JButton("Hapus");
        ubahButton.setEnabled(false);
        hapusButton.setEnabled(false);
        cariPanel = new javax.swing.JPanel();
        cariField = new javax.swing.JTextField(18);
        cariButton = new javax.swing.JButton("Cari");
        tabelScroll = new javax.swing.JScrollPane();
        pelangganTable = new javax.swing.JTable();
        statusLabel = new javax.swing.JLabel("Menampilkan 0 Pelanggan");

        setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
        setLayout(new java.awt.BorderLayout(0, 8));
        atasPanel.setLayout(new java.awt.BorderLayout());
        tombolPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 0));
        tombolPanel.add(tambahButton);
        tombolPanel.add(ubahButton);
        tombolPanel.add(hapusButton);
        atasPanel.add(tombolPanel, java.awt.BorderLayout.WEST);
        cariPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 8, 0));
        cariPanel.add(cariField);
        cariPanel.add(cariButton);
        atasPanel.add(cariPanel, java.awt.BorderLayout.EAST);
        add(atasPanel, java.awt.BorderLayout.NORTH);

        pelangganTable.setModel(model);
        pelangganTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        pelangganTable.setAutoCreateRowSorter(true);
        tabelScroll.setViewportView(pelangganTable);
        add(tabelScroll, java.awt.BorderLayout.CENTER);
        add(statusLabel, java.awt.BorderLayout.SOUTH);
    }
    //GEN-END:initComponents

    //GEN-BEGIN:variables
    private javax.swing.JPanel atasPanel, tombolPanel, cariPanel;
    private javax.swing.JScrollPane tabelScroll;
    private javax.swing.JTable pelangganTable;
    private javax.swing.JButton tambahButton, ubahButton, hapusButton, cariButton;
    private javax.swing.JTextField cariField;
    private javax.swing.JLabel statusLabel;
    //GEN-END:variables
}
