package service;

import java.util.List;
import model.Perangkat;

/**
 * Implementasi PerhitunganService.
 */
public class PerhitunganServiceImpl implements PerhitunganService {

    @Override
    public double hitungDayaTotalRumah(List<Perangkat> list) {
        double total = 0;
        for (Perangkat p : list) total += p.hitungDayaTotal();
        return total;
    }

    @Override
    public double estimasiEnergiPerHariKwh(List<Perangkat> list) {
        double total = 0;
        for (Perangkat p : list) total += p.estimasiEnergiPerHariKwh();
        return total;
    }

    @Override
    public double estimasiEnergiPerBulanKwh(List<Perangkat> list, int hariDalamBulan) {
        return estimasiEnergiPerHariKwh(list) * hariDalamBulan;
    }

    @Override
    public double estimasiBiayaPerBulan(List<Perangkat> list, int hariDalamBulan, double tarifPerKwh) {
        return estimasiEnergiPerBulanKwh(list, hariDalamBulan) * tarifPerKwh;
    }
}
