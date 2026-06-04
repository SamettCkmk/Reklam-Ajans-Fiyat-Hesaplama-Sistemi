package com.reklam.reklam_ajansi.factory.Interface;

public interface IMusteri {
    String getMusteriTipi();
    boolean vergiNoZorunluMu();
    double uygulanacakIndirimOrani(); // Kurumsallara özel indirim
}
