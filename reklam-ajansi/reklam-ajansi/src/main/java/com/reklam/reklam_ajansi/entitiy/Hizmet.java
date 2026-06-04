package com.reklam.reklam_ajansi.entitiy;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Data
@Entity
@Table(name = "hizmet")
public class Hizmet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int hizmetId;

    private String hizmetAdi;
    private double birimFiyat;
    private String birimTipi;

    @OneToMany(mappedBy = "hizmet", cascade = CascadeType.ALL)
    private List<TeklifDetay> teklifDetaylari;
}
