package model;

/**
 * Perangkat (abstract)
 *
 * - Template untuk semua perangkat listrik.
 * - Menyimpan atribut dasar: id, nama, daya (W), jumlah, jamPemakaianPerHari.
 * - Setter/getter memiliki validasi sederhana (encapsulation).
 * - Abstract method hitungDayaTotal() agar subclass wajib mengimplementasikan.
 */
public abstract class Perangkat {
    private String id;
    private String nama;
    private double dayaWatt; // Watt per unit
    private int jumlah;
    private double jamPemakaianPerHari; // jam per hari

    public Perangkat(String id, String nama, double dayaWatt, int jumlah, double jamPemakaianPerHari) {
        this.id = id;
        this.nama = nama;
        setDayaWatt(dayaWatt);
        setJumlah(jumlah);
        setJamPemakaianPerHari(jamPemakaianPerHari);
    }

    // Getters
    public String getId() { return id; }
    public String getNama() { return nama; }
    public double getDayaWatt() { return dayaWatt; }
    public int getJumlah() { return jumlah; }
    public double getJamPemakaianPerHari() { return jamPemakaianPerHari; }

    // Setters with simple validation
    public void setNama(String nama) { this.nama = nama; }
    public void setDayaWatt(double dayaWatt) { if (dayaWatt >= 0) this.dayaWatt = dayaWatt; }
    public void setJumlah(int jumlah) { if (jumlah >= 0) this.jumlah = jumlah; }
    public void setJamPemakaianPerHari(double jam) { if (jam >= 0 && jam <= 24) this.jamPemakaianPerHari = jam; }

    /**
     * hitungDayaTotal: wajib diimplementasikan subclass.
     * @return total daya (W)
     */
    public abstract double hitungDayaTotal();

    /**
     * estimasiEnergiPerHariKwh
     * @return energi per hari dalam kWh
     */
    public double estimasiEnergiPerHariKwh() {
        return (hitungDayaTotal() * getJamPemakaianPerHari()) / 1000.0;
    }

    @Override
    public String toString() {
        return id + " | " + nama + " | " + dayaWatt + "W x " + jumlah + " | " + jamPemakaianPerHari + "h";
    }
}
