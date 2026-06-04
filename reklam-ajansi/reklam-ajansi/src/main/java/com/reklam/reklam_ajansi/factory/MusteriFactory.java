package com.reklam.reklam_ajansi.factory;

import com.reklam.reklam_ajansi.factory.Interface.IMusteri;

public class MusteriFactory {
    
    // Nesne üretimini gizleyen Fabrika Metodu
    public static IMusteri getMusteriTipi(String tip) {
        if (tip.equalsIgnoreCase("BIREYSEL")) {
            return new BireyselMusteri();
        } else if (tip.equalsIgnoreCase("KURUMSAL")) {
            return new KurumsalMusteri();
        }
        throw new IllegalArgumentException("Hatalı Müşteri Tipi: " + tip);
    }
}
