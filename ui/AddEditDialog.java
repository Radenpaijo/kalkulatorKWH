package ui;

import javax.swing.*;
import java.awt.*;
import model.Perangkat;
import model.PerangkatAktif;
import model.PerangkatResistif;
import util.Validator;

/**
 * AddEditDialog - modal dialog for add/edit device entries.
 */
public class AddEditDialog extends JDialog {
    private JTextField tfId = new JTextField(12);
    private JTextField tfNama = new JTextField(20);
    private JTextField tfDaya = new JTextField(8);
    private JTextField tfJumlah = new JTextField(6);
    private JTextField tfJam = new JTextField(6);
    private JCheckBox cbButuhStabilizer = new JCheckBox("Butuh Stabilizer?");
    private JComboBox<String> cbTipe = new JComboBox<>(new String[]{"AKTIF","RESISTIF"});
    private Perangkat perangkatResult = null;

    public AddEditDialog(Frame owner, String title, Perangkat existing) {
        super(owner, title, true);
        setLayout(new BorderLayout());
        JPanel form = new JPanel(new GridLayout(0,2,6,6));
        form.setBorder(BorderFactory.createEmptyBorder(8,8,8,8));
        form.add(new JLabel("Tipe:")); form.add(cbTipe);
        form.add(new JLabel("ID:")); form.add(tfId);
        form.add(new JLabel("Nama:")); form.add(tfNama);
        form.add(new JLabel("Daya (W):")); form.add(tfDaya);
        form.add(new JLabel("Jumlah:")); form.add(tfJumlah);
        form.add(new JLabel("Jam/hari:")); form.add(tfJam);
        form.add(new JLabel("")); form.add(cbButuhStabilizer);
        add(form, BorderLayout.CENTER);

        JPanel buttons = new JPanel();
        JButton ok = new JButton("OK"); JButton cancel = new JButton("Batal");
        buttons.add(ok); buttons.add(cancel);
        add(buttons, BorderLayout.SOUTH);

        if (existing != null) {
            tfId.setText(existing.getId()); tfId.setEditable(false);
            tfNama.setText(existing.getNama());
            tfDaya.setText(Double.toString(existing.getDayaWatt()));
            tfJumlah.setText(Integer.toString(existing.getJumlah()));
            tfJam.setText(Double.toString(existing.getJamPemakaianPerHari()));
            if (existing instanceof PerangkatAktif) {
                cbTipe.setSelectedItem("AKTIF");
                cbButuhStabilizer.setSelected(((PerangkatAktif)existing).isButuhStabilizer());
            } else {
                cbTipe.setSelectedItem("RESISTIF");
                cbButuhStabilizer.setSelected(false);
            }
            cbTipe.setEnabled(false);
        }

        ok.addActionListener(e -> {
            if (!Validator.isNonEmpty(tfId.getText())) { JOptionPane.showMessageDialog(this, "ID kosong"); return; }
            if (!Validator.isNonEmpty(tfNama.getText())) { JOptionPane.showMessageDialog(this, "Nama kosong"); return; }
            if (!Validator.isPositiveDouble(tfDaya.getText())) { JOptionPane.showMessageDialog(this, "Daya harus angka >=0"); return; }
            if (!Validator.isPositiveInt(tfJumlah.getText())) { JOptionPane.showMessageDialog(this, "Jumlah harus integer >=0"); return; }
            if (!Validator.isPositiveDouble(tfJam.getText())) { JOptionPane.showMessageDialog(this, "Jam harus angka >=0"); return; }
            String id = tfId.getText().trim();
            String nama = tfNama.getText().trim();
            double daya = Double.parseDouble(tfDaya.getText().trim());
            int jumlah = Integer.parseInt(tfJumlah.getText().trim());
            double jam = Double.parseDouble(tfJam.getText().trim());
            String tipe = (String)cbTipe.getSelectedItem();
            if ("AKTIF".equalsIgnoreCase(tipe)) {
                perangkatResult = new PerangkatAktif(id, nama, daya, jumlah, jam, cbButuhStabilizer.isSelected());
            } else {
                perangkatResult = new PerangkatResistif(id, nama, daya, jumlah, jam);
            }
            setVisible(false);
        });

        cancel.addActionListener(e -> {
            perangkatResult = null;
            setVisible(false);
        });

        pack();
        setLocationRelativeTo(owner);
    }

    public Perangkat getPerangkat() { return perangkatResult; }
}
