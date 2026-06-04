package com.reklam.reklam_ajansi.factory;

public class HizmetFactory {
    public static BaskiHizmeti getBaskiTipi(String tip) {
        if (tip.equalsIgnoreCase("KARTVIZIT")) {
            return new KartvizitUretim();
        } else if (tip.equalsIgnoreCase("BRANDA")) {
            return new BrandaUretim();
        }
        throw new IllegalArgumentException("Bilinmeyen hizmet: " + tip);
    }
}
