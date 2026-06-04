package com.reklam.reklam_ajansi.decorator;

public abstract class HizmetDecorator implements HizmetBileseni {
    protected HizmetBileseni bezenenHizmet; // İçine alacağı temel hizmet

    public HizmetDecorator(HizmetBileseni bezenenHizmet) {
        this.bezenenHizmet = bezenenHizmet;
    }

    @Override
    public String getAciklama() {
        return bezenenHizmet.getAciklama();
    }

    @Override
    public double getFiyat() {
        return bezenenHizmet.getFiyat();
    }
}