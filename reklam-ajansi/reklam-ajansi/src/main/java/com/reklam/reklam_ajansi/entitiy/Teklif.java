package com.reklam.reklam_ajansi.entitiy;


import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Data
@Entity
@Table(name = "teklif")
public class Teklif {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int teklifId;

    private LocalDate tarih;
    private String durum;
    private double toplamTutar;

    @ManyToOne
    @JoinColumn(name = "musteri_id")
    private Musteri musteri;

    @ManyToOne
    @JoinColumn(name = "yonetici_id")
    private Yonetici yonetici;

    @OneToMany(mappedBy = "teklif", cascade = CascadeType.ALL)
    private List<TeklifDetay> teklifDetaylari;
}
