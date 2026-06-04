package com.reklam.reklam_ajansi.factory;

import com.reklam.reklam_ajansi.factory.Interface.IMusteri;

public class BireyselMusteri implements IMusteri {
    @Override
    public String getMusteriTipi() { return "BİREYSEL"; }

    @Override
    public boolean vergiNoZorunluMu() { return false; } // Bireyselde vergi no olmaz

    @Override
    public double uygulanacakIndirimOrani() { return 0.0; } // İndirim yok
}
