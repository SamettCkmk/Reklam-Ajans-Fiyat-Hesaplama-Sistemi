package com.reklam.reklam_ajansi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;

// Entity ve Repository importlarımız 
import com.reklam.reklam_ajansi.entitiy.Musteri;
import com.reklam.reklam_ajansi.entitiy.Teklif;
import com.reklam.reklam_ajansi.entitiy.TeklifDetay;
import com.reklam.reklam_ajansi.repository.MusteriRepository;
import com.reklam.reklam_ajansi.repository.TeklifRepository; 
import com.reklam.reklam_ajansi.repository.TeklifDetayRepository;
import com.reklam.reklam_ajansi.service.MusteriService;

// Decorator kalıbı sınıflarımız
import com.reklam.reklam_ajansi.decorator.*;

// YENİ: Strategy kalıbı sınıflarımız
import com.reklam.reklam_ajansi.strategy.*;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@SpringBootApplication
public class ReklamAjansiApplication {

    @Autowired
    private MusteriService musteriService;
    @Autowired
    private MusteriRepository musteriRepository;
    @Autowired
    private TeklifRepository teklifRepository;
    @Autowired
    private TeklifDetayRepository teklifDetayRepository;

    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(ReklamAjansiApplication.class);
        app.setLogStartupInfo(false);
        app.run(args);
    }

    @Bean
    @Profile("!test") 
    public CommandLineRunner terminalUygulamasi() {
        return args -> {
            Scanner scanner = new Scanner(System.in);
            boolean cikisYapildi = false;

            System.out.println("==================================================");
            System.out.println("  REKLAM AJANSI MÜŞTERİ YÖNETİM SİSTEMİ (V3.0)");
            System.out.println("==================================================");

            while (!cikisYapildi) {
                System.out.println("\nLütfen yapmak istediğiniz işlemi seçin:");
                System.out.println("1) Yeni Müşteri Ekle");
                System.out.println("2) Kayıtlı Müşterileri Listele");
                System.out.println("3) Yeni Sipariş Oluştur ve DB'ye Kaydet (Decorator)");
                System.out.println("4) İndirim Uygula ve Fatura Kes (Strategy)"); // YENİ MENÜ
                System.out.println("5) Çıkış Yap");
                System.out.print("Seçiminiz (1/2/3/4/5): ");

                String secim = scanner.nextLine();

                switch (secim) {
                    case "1":
                        System.out.println("\n--- YENİ MÜŞTERİ KAYDI ---");
                        System.out.print("Müşteri Tipi (Bireysel / Kurumsal): ");
                        String tip = scanner.nextLine(); 
                        System.out.print("Müşteri Adı Soyadı: ");
                        String ad = scanner.nextLine();
                        System.out.print("Telefon Numarası: ");
                        String tel = scanner.nextLine();
                        String sirket = "-", vergi = "-";

                        if (tip.equalsIgnoreCase("KURUMSAL")) {
                            System.out.print("Şirket Adı: ");
                            sirket = scanner.nextLine();
                            System.out.print("Vergi Numarası: ");
                            vergi = scanner.nextLine();
                        }

                        Musteri yeniMusteri = new Musteri();
                        yeniMusteri.setAdSoyad(ad); yeniMusteri.setSirketAdi(sirket);
                        yeniMusteri.setTelefon(tel); yeniMusteri.setVergiNo(vergi);
                        musteriService.musteriKaydet(yeniMusteri, tip);
                        System.out.println(">>> İşlem Tamamlandı!");
                        break;

                    case "2":
                        System.out.println("\n--- KAYITLI MÜŞTERİLER LİSTESİ ---");
                        List<Musteri> musteriler = musteriRepository.findAll(); 
                        if (musteriler.isEmpty()) System.out.println(">>> Sistemde kayıtlı müşteri yok.");
                        for (Musteri m : musteriler) {
                            System.out.println("ID: " + m.getMusteriId() + " | Ad: " + m.getAdSoyad() + " | Tel: " + m.getTelefon());
                        }
                        break;

                    case "3":
                        System.out.println("\n--- YENİ SİPARİŞ OLUŞTUR VE KAYDET ---");
                        System.out.print("Teklif yapılacak Müşteri ID'sini girin: ");
                        int musteriId = Integer.parseInt(scanner.nextLine());
                        Optional<Musteri> musteriOpt = musteriRepository.findById(musteriId);
                        
                        if (musteriOpt.isPresent()) {
                            HizmetBileseni siparis = new StandartKartvizit();
                            System.out.print("Parlak Selefon eklensin mi? (+150 TL) (E/H): ");
                            if (scanner.nextLine().equalsIgnoreCase("E")) siparis = new ParlakSelefonDecorator(siparis);
                            
                            System.out.print("Lak Kabartma eklensin mi? (+200 TL) (E/H): ");
                            if (scanner.nextLine().equalsIgnoreCase("E")) siparis = new KabartmaDecorator(siparis);

                            Teklif yeniTeklif = new Teklif();
                            yeniTeklif.setMusteri(musteriOpt.get());
                            yeniTeklif.setTarih(java.time.LocalDate.now());
                            yeniTeklif.setToplamTutar(siparis.getFiyat()); 
                            yeniTeklif = teklifRepository.save(yeniTeklif);

                            TeklifDetay detay = new TeklifDetay();
                            detay.setTeklif(yeniTeklif);
                            detay.setAraToplam(siparis.getFiyat());
                            detay.setAciklama(siparis.getAciklama()); 
                            teklifDetayRepository.save(detay);

                            System.out.println(">>> Sipariş Kaydedildi! (Oluşan Teklif ID: " + yeniTeklif.getTeklifId() + ")");
                        }
                        break;

                    case "4":
                        // STRATEGY PATTERN (DAVRANIŞSAL KALIP) UYGULAMASI
                        System.out.println("\n--- İNDİRİM VE FATURA HESAPLAMA (STRATEGY) ---");
                        System.out.print("Hesaplanacak Teklif (Sipariş) ID'sini girin: ");
                        int tId = Integer.parseInt(scanner.nextLine());
                        Optional<Teklif> tOpt = teklifRepository.findById(tId);

                        if (tOpt.isPresent()) {
                            Teklif t = tOpt.get();
                            double hamTutar = t.getToplamTutar();
                            System.out.println("Teklifin Ham Tutarı: " + hamTutar + " TL");
                            
                            System.out.println("Uygulanacak Stratejiyi Seçin:");
                            System.out.println("A) İndirim Yok (Standart)");
                            System.out.println("B) Kurumsal Müşteri İndirimi (%10)");
                            System.out.println("C) Bahar Kampanyası (1000 TL üzerine 200 TL indirim)");
                            System.out.print("Seçiminiz (A/B/C): ");
                            String stratejiSecim = scanner.nextLine();

                            FaturaHesaplayici hesaplayici = new FaturaHesaplayici();

                            if (stratejiSecim.equalsIgnoreCase("B")) {
                                hesaplayici.setStrateji(new KurumsalIndirimStratejisi());
                            } else if (stratejiSecim.equalsIgnoreCase("C")) {
                                hesaplayici.setStrateji(new BaharKampanyasiStratejisi());
                            } else {
                                hesaplayici.setStrateji(new IndirimYokStratejisi());
                            }

                            // Seçilen stratejiye göre tutar run-time'da (çalışma zamanında) değişiyor!
                            double netTutar = hesaplayici.netTutarHesapla(hamTutar);
                            
                            System.out.println("\n>>> FATURA KESİLDİ <<<");
                            System.out.println("Müşteri: " + t.getMusteri().getAdSoyad());
                            System.out.println("Ödenecek NET Tutar: " + netTutar + " TL");
                            
                        } else {
                            System.out.println(">>> HATA: Teklif bulunamadı!");
                        }
                        break;

                    case "5":
                        System.out.println("\nSistemden çıkılıyor. İyi günler dileriz!");
                        cikisYapildi = true;
                        break;

                    default:
                        System.out.println(">>> GEÇERSİZ SEÇİM!");
                        break;
                }
            }
            System.exit(0);
        };
    }
}