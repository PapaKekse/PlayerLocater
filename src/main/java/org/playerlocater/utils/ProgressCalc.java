package org.playerlocater.utils;

public class ProgressCalc {

    public static double CalcBossbarProggres(int seconds) {
        Double calc = 1.0 / (seconds - 1);
        return calc;
    }


}
