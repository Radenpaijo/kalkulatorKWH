package service;

/**
 * RekomendasiService
 * - helper untuk rekomendasi ampere MCB/panel.
 * - I = P / V * safetyFactor
 */
public class RekomendasiService {

    public static int rekomendasiAmpere(double dayaTotalWatt, double teganganVolt, double safetyFactor) {
        if (teganganVolt <= 0) teganganVolt = 220.0;
        double i = (dayaTotalWatt / teganganVolt) * safetyFactor;
        int amp = (int) Math.ceil(i);
        int[] standar = {1,2,4,6,10,16,20,25,32,40,50,63,80,100};
        for (int s : standar) if (amp <= s) return s;
        return amp;
    }
}
