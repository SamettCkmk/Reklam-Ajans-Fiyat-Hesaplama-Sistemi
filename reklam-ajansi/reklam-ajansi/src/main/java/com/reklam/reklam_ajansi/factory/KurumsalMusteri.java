package com.reklam.reklam_ajansi.factory;

import com.reklam.reklam_ajansi.factory.Interface.IMusteri;

public class KurumsalMusteri implements IMusteri {
    @Override
    public String getMusteriTipi() { return "KURUMSAL"; }

    @Override
    public boolean vergiNoZorunluMu() { return true; } // Kurumsalda vergi no şarttır

    @Override
    public double uygulanacakIndirimOrani() { return 0.10; } // %10 Kurumsal İndirimi
}
