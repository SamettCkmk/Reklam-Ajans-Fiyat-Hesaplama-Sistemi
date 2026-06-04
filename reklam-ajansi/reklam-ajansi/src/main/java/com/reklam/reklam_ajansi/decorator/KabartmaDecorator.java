package com.reklam.reklam_ajansi.decorator;

public class KabartmaDecorator extends HizmetDecorator {
    public KabartmaDecorator(HizmetBileseni bezenenHizmet) {
        super(bezenenHizmet);
    }

    @Override
    public String getAciklama() {
        return super.getAciklama() + " + Lak Kabartma";
    }

    @Override
    public double getFiyat() {
        return super.getFiyat() + 200.0; // 200 TL ek ücret
    }
}
