package com.reklam.reklam_ajansi;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.reklam.reklam_ajansi.strategy.*;

public class FaturaStratejiTest {

    private FaturaHesaplayici hesaplayici;

    @BeforeEach
    public void setup() {
        // Her testten önce temiz bir hesaplayıcı oluşturuyoruz
        hesaplayici = new FaturaHesaplayici(); 
    }

    // TC01: İndirimsiz Standart İşlem
    @Test
    public void testIndirimYok_Basarili() {
        double hamTutar = 1000.0;
        // Varsayılan strateji IndirimYokStratejisi'dir.
        
        double netTutar = hesaplayici.netTutarHesapla(hamTutar);
        
        assertEquals(1000.0, netTutar, "Tutar değişmemeli!");
    }

    // TC02: Kurumsal Müşteri %10 İndirim İşlemi
    @Test
    public void testKurumsalIndirim_Basarili() {
        double hamTutar = 1000.0;
        
        // Stratejiyi dinamik olarak "Kurumsal" olarak değiştiriyoruz
        hesaplayici.setStrateji(new KurumsalIndirimStratejisi());
        double netTutar = hesaplayici.netTutarHesapla(hamTutar);
        
        // 1000 TL'nin %10 indirimlisi 900 TL yapmalıdır.
        assertEquals(900.0, netTutar, "Kurumsal %10 indirim yanlış hesaplandı!");
    }

    // TC03: 1000 TL Üzeri Bahar Kampanyası İşlemi
    @Test
    public void testBaharKampanyasi_KosulSaglandi() {
        double hamTutar = 1200.0; // 1000 TL'den büyük
        
        hesaplayici.setStrateji(new BaharKampanyasiStratejisi());
        double netTutar = hesaplayici.netTutarHesapla(hamTutar);
        
        // 1200 - 200 = 1000 TL olmalıdır.
        assertEquals(1000.0, netTutar, "Bahar kampanyası 200 TL indirimi yanlış uyguladı!");
    }

    // TC04: 1000 TL Altı Bahar Kampanyası (İndirim Reddi)
    @Test
    public void testBaharKampanyasi_KosulSaglanmadi() {
        double hamTutar = 800.0; // 1000 TL'den küçük, indirim olmamalı
        
        hesaplayici.setStrateji(new BaharKampanyasiStratejisi());
        double netTutar = hesaplayici.netTutarHesapla(hamTutar);
        
        // Fiyat değişmemeli, 800 olarak kalmalı
        assertEquals(800.0, netTutar, "Tutar 1000 TL altındayken indirim yapılmamalı!");
    }
}