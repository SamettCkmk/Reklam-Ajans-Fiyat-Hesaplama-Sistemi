package com.reklam.reklam_ajansi.decorator;

public class StandartKartvizit implements HizmetBileseni {
    @Override
    public String getAciklama() {
        return "Standart Kartvizit (1000 Adet)";
    }

    @Override
    public double getFiyat() {
        return 500.0; // Temel fiyat
    }
}