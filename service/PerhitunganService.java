package service;

import java.util.List;
import model.Perangkat;

/**
 * Interface kontrak untuk perhitungan daya & energi.
 */
public interface PerhitunganService {
    double hitungDayaTotalRumah(List<Perangkat> list);
    double estimasiEnergiPerHariKwh(List<Perangkat> list);
    double estimasiEnergiPerBulanKwh(List<Perangkat> list, int hariDalamBulan);
    double estimasiBiayaPerBulan(List<Perangkat> list, int hariDalamBulan, double tarifPerKwh);
}
