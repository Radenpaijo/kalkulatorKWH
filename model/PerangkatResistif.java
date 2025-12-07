package model;

/**
 * PerangkatResistif represents resistive devices (e.g., heater, iron).
 * Implementasi hitungDayaTotal sama dengan PerangkatAktif but separated for demonstration.
 */
public class PerangkatResistif extends Perangkat {
    public PerangkatResistif(String id, String nama, double dayaWatt, int jumlah, double jamPemakaianPerHari) {
        super(id, nama, dayaWatt, jumlah, jamPemakaianPerHari);
    }

    @Override
    public double hitungDayaTotal() {
        return getDayaWatt() * getJumlah();
    }
}
