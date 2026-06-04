package com.reklam.reklam_ajansi.entitiy;
import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Data
@Entity
@Table(name = "musteri")
public class Musteri {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int musteriId;

    private String adSoyad;
    private String sirketAdi;
    private String telefon;
    private String vergiNo;

    @OneToMany(mappedBy = "musteri", cascade = CascadeType.ALL)
    private List<Teklif> teklifler;
}