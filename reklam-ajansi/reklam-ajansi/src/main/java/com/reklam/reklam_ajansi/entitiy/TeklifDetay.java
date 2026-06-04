package com.reklam.reklam_ajansi.entitiy;



import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "teklif_detay")
public class TeklifDetay {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int detayId;

    private int miktar;
    private double araToplam;

    @ManyToOne
    @JoinColumn(name = "teklif_id")
    private Teklif teklif;

    @ManyToOne
    @JoinColumn(name = "hizmet_id")
    private Hizmet hizmet;
    
 // TeklifDetay.java içine eklenecek alan
    private String aciklama; // Decorator'den gelen metni buraya kaydedeceğiz.
}
