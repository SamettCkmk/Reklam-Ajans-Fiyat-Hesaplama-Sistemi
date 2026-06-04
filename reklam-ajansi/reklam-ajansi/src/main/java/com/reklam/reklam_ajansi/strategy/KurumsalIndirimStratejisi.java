package com.reklam.reklam_ajansi.strategy;

public class KurumsalIndirimStratejisi implements IndirimStratejisi {
    @Override
    public double indirimUygula(double toplamTutar) {
        return toplamTutar * 0.90; // %10 indirim uygular
    }
}