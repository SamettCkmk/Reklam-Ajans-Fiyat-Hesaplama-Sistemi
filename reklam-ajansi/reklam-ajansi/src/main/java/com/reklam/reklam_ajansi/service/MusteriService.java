package com.reklam.reklam_ajansi.service;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.reklam.reklam_ajansi.entitiy.Musteri;
import com.reklam.reklam_ajansi.factory.Interface.IMusteri;
import com.reklam.reklam_ajansi.factory.MusteriFactory;
import com.reklam.reklam_ajansi.repository.MusteriRepository;

@Service
public class MusteriService {
    @Autowired
    private MusteriRepository musteriRepository;

    public boolean musteriKaydet(Musteri musteri, String musteriTipiParametresi) {
        // 1. Factory kalıbından ilgili müşteri iş mantığını çağırıyoruz
        IMusteri musteriIsMantiği = MusteriFactory.getMusteriTipi(musteriTipiParametresi);

        // 2. Temel kural: İsim boş olamaz
        if (musteri.getAdSoyad() == null || musteri.getAdSoyad().trim().isEmpty()) {
            return false; 
        }

        // 3. FACTORY KURALI: Eğer Kurumsal ise Vergi No ve Şirket Adı zorunludur!
        if (musteriIsMantiği.vergiNoZorunluMu()) {
            if (musteri.getVergiNo() == null || musteri.getVergiNo().isEmpty() ||
                musteri.getSirketAdi() == null || musteri.getSirketAdi().isEmpty()) {
                System.out.println("Hata: Kurumsal müşterilerin Şirket Adı ve Vergi No girmesi zorunludur!");
                return false;
            }
        } else {
            // Bireysel müşteri ise vergi no ve şirkete "-" koyarak kurtarıyoruz
            musteri.setSirketAdi("-");
            musteri.setVergiNo("-");
        }
        
        // Tüm kurallardan geçtiyse veritabanına kaydet
        musteriRepository.save(musteri);
        return true;
    }
}