package com.reklam.reklam_ajansi;

import org.junit.jupiter.api.Test;
import com.reklam.reklam_ajansi.decorator.*;

import static org.junit.jupiter.api.Assertions.*;

public class SiparisDecoratorTest {

    // TC01: Sadece Standart Kartvizit Siparişi
    @Test
    public void testStandartSiparis() {
        HizmetBileseni siparis = new StandartKartvizit();
        
        assertEquals(500.0, siparis.getFiyat());
        assertEquals("Standart Kartvizit (1000 Adet)", siparis.getAciklama());
    }

    // TC02: Standart Kartvizit + Parlak Selefon Eklenmesi
    @Test
    public void testParlakSelefonluSiparis() {
        HizmetBileseni siparis = new StandartKartvizit();
        // Dekoratör ile sarmalıyoruz!
        siparis = new ParlakSelefonDecorator(siparis); 
        
        // 500 + 150 = 650 olmalı
        assertEquals(650.0, siparis.getFiyat());
        assertTrue(siparis.getAciklama().contains("Parlak Selefon Kaplama"));
    }

    // TC03: Full Paket (Standart + Parlak Selefon + Kabartma)
    @Test
    public void testFullPaketSiparis() {
        HizmetBileseni siparis = new StandartKartvizit();
        siparis = new ParlakSelefonDecorator(siparis);
        siparis = new KabartmaDecorator(siparis); // Üst üste sarmalıyoruz (Matruşka gibi)
        
        // 500 + 150 + 200 = 850 olmalı
        assertEquals(850.0, siparis.getFiyat());
        assertTrue(siparis.getAciklama().contains("Lak Kabartma"));
    }
}