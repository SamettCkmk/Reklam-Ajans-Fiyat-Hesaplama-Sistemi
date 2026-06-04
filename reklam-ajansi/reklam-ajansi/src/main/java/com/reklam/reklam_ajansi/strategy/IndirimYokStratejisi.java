package com.reklam.reklam_ajansi.strategy;

public class IndirimYokStratejisi implements IndirimStratejisi {
    @Override
    public double indirimUygula(double toplamTutar) {
        return toplamTutar; // İndirim yok, tutar aynen kalır
    }
}