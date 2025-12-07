package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.*;
import model.Perangkat;
import model.PerangkatAktif;
import model.PerangkatResistif;
import service.PerhitunganService;
import service.PerhitunganServiceImpl;
import service.RekomendasiService;
import util.IOHelper;
import java.io.File;

/**
 * MainFrame: UI utama (Swing)
 */
public class MainFrame extends JFrame {
    private java.util.List<Perangkat> perangkatList = new ArrayList<>();
    private DefaultTableModel tableModel;
    private PerhitunganService perhitungan = new PerhitunganServiceImpl();

    private JTable table;
    private JLabel lblDayaTotal = new JLabel("0 W");
    private JLabel lblEnergiBulan = new JLabel("0 kWh");
    private JLabel lblBiayaBulan = new JLabel("Rp 0.00");
    private JTextField tfTarif = new JTextField("1444.7",8);
    private JTextField tfTegangan = new JTextField("220",6);
    private JTextField tfHari = new JTextField("30",4);

    public MainFrame() {
        super("Sistem Estimasi Kebutuhan Daya - Java OOP");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900,520);
        setLayout(new BorderLayout());

        String[] cols = {"ID","Nama","Tipe","Daya(W)","Jumlah","Jam/hari","Total Daya(W)","Extra"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int row, int col) { return false; }
        };
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel left = new JPanel(new GridLayout(0,1,6,6));
        left.setBorder(BorderFactory.createEmptyBorder(8,8,8,8));
        JButton btnAdd = new JButton("Tambah");
        JButton btnEdit = new JButton("Edit");
        JButton btnDel = new JButton("Hapus");
        JButton btnLoad = new JButton("Load CSV");
        JButton btnSave = new JButton("Save CSV");
        JButton btnHitung = new JButton("Hitung Estimasi");
        left.add(btnAdd); left.add(btnEdit); left.add(btnDel); left.add(btnLoad); left.add(btnSave); left.add(btnHitung);
        add(left, BorderLayout.WEST);

        JPanel right = new JPanel();
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));
        right.setBorder(BorderFactory.createEmptyBorder(8,8,8,8));
        right.add(new JLabel("Tarif PLN (Rp/kWh):")); right.add(tfTarif);
        right.add(new JLabel("Hari/bulan:")); right.add(tfHari);
        right.add(new JLabel("Tegangan (V):")); right.add(tfTegangan);
        right.add(Box.createVerticalStrut(10));
        right.add(new JLabel("Total Daya Rumah:")); right.add(lblDayaTotal);
        right.add(new JLabel("Energi per Bulan (kWh):")); right.add(lblEnergiBulan);
        right.add(new JLabel("Perkiraan Biaya per Bulan (Rp):")); right.add(lblBiayaBulan);
        right.add(Box.createVerticalStrut(10));
        JButton btnRekom = new JButton("Rekomendasi MCB");
        right.add(btnRekom);
        add(right, BorderLayout.EAST);

        btnAdd.addActionListener(e -> {
            AddEditDialog d = new AddEditDialog(this, "Tambah Perangkat", null);
            d.setVisible(true);
            Perangkat p = d.getPerangkat();
            if (p != null) {
                perangkatList.add(p);
                refreshTable();
            }
        });

        btnEdit.addActionListener(e -> {
            int sel = table.getSelectedRow();
            if (sel < 0) { JOptionPane.showMessageDialog(this, "Pilih baris untuk edit"); return; }
            String id = (String)tableModel.getValueAt(sel,0);
            Perangkat existing = findById(id);
            if (existing == null) return;
            AddEditDialog d = new AddEditDialog(this, "Edit Perangkat", existing);
            d.setVisible(true);
            Perangkat updated = d.getPerangkat();
            if (updated != null) {
                for (int i=0;i<perangkatList.size();i++) {
                    if (perangkatList.get(i).getId().equals(id)) {
                        perangkatList.set(i, updated);
                        break;
                    }
                }
                refreshTable();
            }
        });

        btnDel.addActionListener(e -> {
            int sel = table.getSelectedRow();
            if (sel < 0) { JOptionPane.showMessageDialog(this, "Pilih baris untuk hapus"); return; }
            String id = (String)tableModel.getValueAt(sel,0);
            perangkatList.removeIf(p -> p.getId().equals(id));
            refreshTable();
        });

        btnLoad.addActionListener(e -> {
            JFileChooser fc = new JFileChooser(".");
            if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                File f = fc.getSelectedFile();
                try {
                    perangkatList = IOHelper.loadFromCsv(f.getAbsolutePath());
                    refreshTable();
                    JOptionPane.showMessageDialog(this, "Load sukses (" + perangkatList.size() + " items)");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Gagal load: "+ex.getMessage());
                }
            }
        });

        btnSave.addActionListener(e -> {
            JFileChooser fc = new JFileChooser(".");
            if (fc.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                File f = fc.getSelectedFile();
                try {
                    IOHelper.saveToCsv(f.getAbsolutePath(), perangkatList);
                    JOptionPane.showMessageDialog(this, "Save sukses");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Gagal save: "+ex.getMessage());
                }
            }
        });

        btnHitung.addActionListener(e -> hitungDanTampilkan());

        btnRekom.addActionListener(e -> {
            double daya = perhitungan.hitungDayaTotalRumah(perangkatList);
            double teg = Double.parseDouble(tfTegangan.getText());
            int rekom = RekomendasiService.rekomendasiAmpere(daya, teg, 1.25);
            JOptionPane.showMessageDialog(this, "Daya total: " + String.format("%.2f W", daya) + "\nRekomendasi MCB: " + rekom + " A");
        });

        addSampleData();
        refreshTable();
    }

    private void addSampleData() {
        perangkatList.add(new PerangkatAktif("P001","Kulkas",150,1,24.0,false));
        perangkatList.add(new PerangkatResistif("P002","Setrika",800,1,0.5));
        perangkatList.add(new PerangkatAktif("P003","Lampu LED",10,10,5.0,false));
    }

    private Perangkat findById(String id) {
        for (Perangkat p : perangkatList) if (p.getId().equals(id)) return p;
        return null;
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Perangkat p : perangkatList) {
            String tipe = p instanceof PerangkatAktif ? "AKTIF" : "RESISTIF";
            String extra = p instanceof PerangkatAktif ? ("Stab:" + ((PerangkatAktif)p).isButuhStabilizer()) : "";
            tableModel.addRow(new Object[]{
                p.getId(),
                p.getNama(),
                tipe,
                p.getDayaWatt(),
                p.getJumlah(),
                p.getJamPemakaianPerHari(),
                String.format("%.2f", p.hitungDayaTotal()),
                extra
            });
        }
        hitungDanTampilkan();
    }

    private void hitungDanTampilkan() {
        try {
            double tarif = Double.parseDouble(tfTarif.getText());
            int hari = Integer.parseInt(tfHari.getText());
            double dayaTotal = perhitungan.hitungDayaTotalRumah(perangkatList);
            double energiBulan = perhitungan.estimasiEnergiPerBulanKwh(perangkatList, hari);
            double biaya = perhitungan.estimasiBiayaPerBulan(perangkatList, hari, tarif);
            lblDayaTotal.setText(String.format("%.2f W", dayaTotal));
            lblEnergiBulan.setText(String.format("%.2f kWh", energiBulan));
            lblBiayaBulan.setText("Rp " + String.format("%,.2f", biaya));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error perhitungan: " + ex.getMessage());
        }
    }
}
