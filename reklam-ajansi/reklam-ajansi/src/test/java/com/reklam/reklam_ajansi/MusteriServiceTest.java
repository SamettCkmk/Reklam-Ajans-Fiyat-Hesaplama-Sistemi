package com.reklam.reklam_ajansi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
// import org.springframework.transaction.annotation.Transactional; // İleride kullanmak istersen diye buraya bıraktım

import com.reklam.reklam_ajansi.entitiy.Musteri;
import com.reklam.reklam_ajansi.service.MusteriService;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest 
@ActiveProfiles("test") // SİHİRLİ KELİME: Terminal menüsünün testleri dondurmasını engeller!
// @Transactional // Eğer test verilerinin testten hemen sonra veritabanından silinmesini istersen başındaki // işaretini kaldır.
public class MusteriServiceTest {

    @Autowired
    private MusteriService musteriService;

    // TC01: Başarılı Kayıt (Veritabanına EKLENİR)
    @Test
    public void testGercekVeritabaninaKayit_Basarili() {
        Musteri musteri = new Musteri();
        musteri.setAdSoyad("E. Samet ÇAKMAK");
        musteri.setSirketAdi("Siber Sözlük A.Ş.");
        musteri.setVergiNo("1234567890");

        boolean sonuc = musteriService.musteriKaydet(musteri, "KURUMSAL");
        
        // Sistem 'true' dönmeli ve veri pgAdmin'de görünmeli
        assertTrue(sonuc, "Kayıt başarılı olmalı ve DB'ye yazılmalı!");
    }

    // TC02: Hatalı Kayıt - İsim Boş (Veritabanına EKLENMEMELİ)
    @Test
    public void testGercekVeritabaninaKayit_IsimBos_Basarisiz() {
        Musteri musteri = new Musteri();
        musteri.setAdSoyad(""); // Kasten boş bırakıldı
        
        boolean sonuc = musteriService.musteriKaydet(musteri, "BIREYSEL");
        
        // Sistem iş kurallarına takılıp 'false' dönmeli, veritabanına veri GİTMEMELİ
        assertFalse(sonuc, "İsim boş olduğu için kayıt reddedilmeli!");
    }

    // TC03: Hatalı Kayıt - Kurumsal Vergi No Eksik (Veritabanına EKLENMEMELİ)
    @Test
    public void testGercekVeritabaninaKayit_KurumsalEksik_Basarisiz() {
        Musteri musteri = new Musteri();
        musteri.setAdSoyad("Emirhan");
        musteri.setSirketAdi("İnönü Siber Ar-Ge"); 
        // Vergi No kasten girilmedi!

        boolean sonuc = musteriService.musteriKaydet(musteri, "KURUMSAL");
        
        // Sistem Factory kurallarına takılıp 'false' dönmeli, veritabanına veri GİTMEMELİ
        assertFalse(sonuc, "Kurumsal müşteride vergi no eksik olduğu için reddedilmeli!");
    }
}