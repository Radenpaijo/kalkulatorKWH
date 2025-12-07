package model;

/**
 * PerangkatAktif represents active electrical devices (e.g., TV, AC).
 * It demonstrates inheritance and can hold additional properties such as 'butuhStabilizer'.
 */
public class PerangkatAktif extends Perangkat {
    private boolean butuhStabilizer;

    public PerangkatAktif(String id, String nama, double dayaWatt, int jumlah, double jamPemakaianPerHari, boolean butuhStabilizer) {
        super(id, nama, dayaWatt, jumlah, jamPemakaianPerHari);
        this.butuhStabilizer = butuhStabilizer;
    }

    public boolean isButuhStabilizer() { return butuhStabilizer; }
    public void setButuhStabilizer(boolean b) { this.butuhStabilizer = b; }

    @Override
    public double hitungDayaTotal() {
        return getDayaWatt() * getJumlah();
    }
}
