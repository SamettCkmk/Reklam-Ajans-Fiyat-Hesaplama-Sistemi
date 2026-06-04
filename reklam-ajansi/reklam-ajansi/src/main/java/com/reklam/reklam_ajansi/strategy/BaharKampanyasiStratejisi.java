package com.reklam.reklam_ajansi.strategy;

public class BaharKampanyasiStratejisi implements IndirimStratejisi {
    @Override
    public double indirimUygula(double toplamTutar) {
        if (toplamTutar >= 1000.0) {
            return toplamTutar - 200.0;
        }
        return toplamTutar;
    }
}