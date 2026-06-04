package com.reklam.reklam_ajansi.factory;

public class BrandaUretim implements BaskiHizmeti {
    @Override
    public double tutarHesapla(int m2) { return m2 * 250.0; }

    @Override
    public String islemDetayi() { return "Folyo Branda Baskısı Hazırlanıyor..."; }
}
