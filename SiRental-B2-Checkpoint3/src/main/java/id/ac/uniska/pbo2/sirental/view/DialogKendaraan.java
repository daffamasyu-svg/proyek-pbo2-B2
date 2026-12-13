package id.ac.uniska.pbo2.sirental.view;

import com.formdev.flatlaf.FlatLaf;
import id.ac.uniska.pbo2.sirental.model.Kendaraan;
import java.awt.Color;
import java.awt.Window;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

/** Dialog tambah/ubah kendaraan. Dialog hanya mengumpulkan dan memvalidasi isian. */
public class DialogKendaraan extends javax.swing.JDialog {
    private final String platNomorAwal;
    private Kendaraan hasil;

    public DialogKendaraan(Window pemilik, String judul, Kendaraan awal) {
        super(pemilik, judul, ModalityType.APPLICATION_MODAL);
        initComponents();
        platNomorAwal = awal == null ? null : awal.platNomor();

        if (awal != null) {
            platNomorField.setText(awal.platNomor());
            platNomorField.setEditable(false);
            merekField.setText(awal.merek());
            tipeField.setText(awal.tipe());
            tarifField.setText(String.valueOf(awal.tarifPerHari()));
            statusCombo.setSelectedItem(awal.status());
        } else {
            statusCombo.setSelectedItem(Kendaraan.STATUS_TERSEDIA);
        }

        pesanLabel.putClientProperty("FlatLaf.styleClass", "small");
        pesanLabel.setForeground(FlatLaf.isLafDark()
                ? new Color(0xFF8A80) : new Color(0xC62828));
        getRootPane().setDefaultButton(simpanButton);
        pack();
        setLocationRelativeTo(pemilik);
    }

    private void batalButtonActionPerformed(java.awt.event.ActionEvent evt) {
        dispose();
    }

    private void simpanButtonActionPerformed(java.awt.event.ActionEvent evt) {
        simpan();
    }

    private void simpan() {
        String plat = platNomorField.getText().trim().toUpperCase();
        String merek = merekField.getText().trim();
        String tipe = tipeField.getText().trim();
        String tarifTeks = tarifField.getText().trim().replace(",", ".");
        String status = String.valueOf(statusCombo.getSelectedItem());

        if (plat.isEmpty()) {
            tandai(platNomorField, "Plat nomor wajib diisi.");
            return;
        }
        if (merek.isEmpty()) {
            tandai(merekField, "Merek kendaraan wajib diisi.");
            return;
        }
        if (tipe.isEmpty()) {
            tandai(tipeField, "Tipe kendaraan wajib diisi.");
            return;
        }

        double tarif;
        try {
            tarif = Double.parseDouble(tarifTeks);
        } catch (NumberFormatException e) {
            tandai(tarifField, "Tarif harus berupa angka, misalnya 350000.");
            return;
        }
        if (!Double.isFinite(tarif) || tarif <= 0) {
            tandai(tarifField, "Tarif per hari harus lebih besar dari 0.");
            return;
        }

        hasil = new Kendaraan(plat, merek, tipe, tarif, status);
        dispose();
    }

    private void tandai(javax.swing.JTextField field, String pesan) {
        pesanLabel.setText(pesan);
        field.requestFocusInWindow();
    }

    public Kendaraan tampilkan() {
        setVisible(true);
        return hasil;
    }

    @SuppressWarnings("unchecked")
    //GEN-BEGIN:initComponents
    private void initComponents() {
        formPanel = new javax.swing.JPanel();
        labelPanel = new javax.swing.JPanel();
        platNomorLabel = new javax.swing.JLabel();
        merekLabel = new javax.swing.JLabel();
        tipeLabel = new javax.swing.JLabel();
        tarifLabel = new javax.swing.JLabel();
        statusLabel = new javax.swing.JLabel();
        isianPanel = new javax.swing.JPanel();
        platNomorField = new javax.swing.JTextField(22);
        merekField = new javax.swing.JTextField(22);
        tipeField = new javax.swing.JTextField(22);
        tarifField = new javax.swing.JTextField(22);
        statusCombo = new javax.swing.JComboBox<>(new String[] {"tersedia", "disewa"});
        bawahPanel = new javax.swing.JPanel();
        pesanLabel = new javax.swing.JLabel(" ");
        tombolPanel = new javax.swing.JPanel();
        batalButton = new javax.swing.JButton("Batal");
        simpanButton = new javax.swing.JButton("Simpan");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);
        getContentPane().setLayout(new java.awt.BorderLayout(0, 10));
        formPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 14, 8, 14));
        formPanel.setLayout(new java.awt.BorderLayout(12, 0));
        labelPanel.setLayout(new java.awt.GridLayout(0, 1, 0, 10));
        platNomorLabel.setLabelFor(platNomorField); platNomorLabel.setText("Plat nomor");
        merekLabel.setLabelFor(merekField); merekLabel.setText("Merek");
        tipeLabel.setLabelFor(tipeField); tipeLabel.setText("Tipe");
        tarifLabel.setLabelFor(tarifField); tarifLabel.setText("Tarif per hari (Rp)");
        statusLabel.setLabelFor(statusCombo); statusLabel.setText("Status");
        labelPanel.add(platNomorLabel); labelPanel.add(merekLabel); labelPanel.add(tipeLabel);
        labelPanel.add(tarifLabel); labelPanel.add(statusLabel);
        isianPanel.setLayout(new java.awt.GridLayout(0, 1, 0, 10));
        isianPanel.add(platNomorField); isianPanel.add(merekField); isianPanel.add(tipeField);
        isianPanel.add(tarifField); isianPanel.add(statusCombo);
        formPanel.add(labelPanel, java.awt.BorderLayout.WEST);
        formPanel.add(isianPanel, java.awt.BorderLayout.CENTER);
        getContentPane().add(formPanel, java.awt.BorderLayout.CENTER);
        bawahPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 14, 12, 14));
        bawahPanel.setLayout(new java.awt.BorderLayout(0, 8));
        bawahPanel.add(pesanLabel, java.awt.BorderLayout.NORTH);
        tombolPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT));
        batalButton.addActionListener(this::batalButtonActionPerformed);
        simpanButton.addActionListener(this::simpanButtonActionPerformed);
        tombolPanel.add(batalButton); tombolPanel.add(simpanButton);
        bawahPanel.add(tombolPanel, java.awt.BorderLayout.CENTER);
        getContentPane().add(bawahPanel, java.awt.BorderLayout.SOUTH);
    }
    //GEN-END:initComponents

    //GEN-BEGIN:variables
    private javax.swing.JPanel formPanel, labelPanel, isianPanel, bawahPanel, tombolPanel;
    private javax.swing.JLabel platNomorLabel, merekLabel, tipeLabel, tarifLabel, statusLabel, pesanLabel;
    private javax.swing.JTextField platNomorField, merekField, tipeField, tarifField;
    private javax.swing.JComboBox<String> statusCombo;
    private javax.swing.JButton batalButton, simpanButton;
    //GEN-END:variables
}
