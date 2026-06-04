package com.reklam.reklam_ajansi.decorator;

public class ParlakSelefonDecorator extends HizmetDecorator {
    public ParlakSelefonDecorator(HizmetBileseni bezenenHizmet) {
        super(bezenenHizmet);
    }

    @Override
    public String getAciklama() {
        return super.getAciklama() + " + Parlak Selefon Kaplama";
    }

    @Override
    public double getFiyat() {
        return super.getFiyat() + 150.0; // 150 TL ek ücret
    }
}
