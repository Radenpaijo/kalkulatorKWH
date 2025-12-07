package util;

import java.io.*;
import java.util.*;
import model.Perangkat;
import model.PerangkatAktif;
import model.PerangkatResistif;

/**
 * IOHelper: save/load CSV
 * Format CSV:
 * tipe,id,nama,dayaWatt,jumlah,jamPemakaianPerHari,extra
 */
public class IOHelper {

    public static void saveToCsv(String path, List<Perangkat> list) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(path))) {
            pw.println("tipe,id,nama,dayaWatt,jumlah,jamPemakaianPerHari,extra");
            for (Perangkat p : list) {
                String tipe = p instanceof PerangkatAktif ? "AKTIF" : "RESISTIF";
                String extra = "";
                if (p instanceof PerangkatAktif) extra = Boolean.toString(((PerangkatAktif)p).isButuhStabilizer());
                pw.printf("%s,%s,%s,%.4f,%d,%.4f,%s%n", tipe, p.getId(), p.getNama(), p.getDayaWatt(), p.getJumlah(), p.getJamPemakaianPerHari(), extra);
            }
        }
    }

    public static List<Perangkat> loadFromCsv(String path) throws IOException {
        List<Perangkat> result = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String header = br.readLine();
            String line;
            while ((line = br.readLine()) != null) {
                String[] a = line.split(",", -1);
                if (a.length < 6) continue;
                String tipe = a[0];
                String id = a[1];
                String nama = a[2];
                double daya = Double.parseDouble(a[3]);
                int jumlah = Integer.parseInt(a[4]);
                double jam = Double.parseDouble(a[5]);
                if ("AKTIF".equalsIgnoreCase(tipe)) {
                    boolean stb = a.length >=7 && Boolean.parseBoolean(a[6]);
                    result.add(new PerangkatAktif(id, nama, daya, jumlah, jam, stb));
                } else {
                    result.add(new PerangkatResistif(id, nama, daya, jumlah, jam));
                }
            }
        }
        return result;
    }
}
