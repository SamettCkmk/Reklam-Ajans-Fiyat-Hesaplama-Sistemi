package com.reklam.reklam_ajansi.entitiy;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Data
@Entity
@Table(name = "yonetici")
public class Yonetici {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int yoneticiId;

    private String adSoyad;
    private String ePosta;
    private String sifre;

    @OneToMany(mappedBy = "yonetici", cascade = CascadeType.ALL)
    private List<Teklif> teklifler;
}