package com.reklam.reklam_ajansi.factory;

public class KartvizitUretim implements BaskiHizmeti {
    @Override
    public double tutarHesapla(int miktar) { return miktar * 0.50; }

    @Override
    public String islemDetayi() { return "Kartvizit Baskısı Hazırlanıyor..."; }
}