package com.reklam.reklam_ajansi.entitiy;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "finans")
public class Finans {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int islemId;

    private String islemTipi;
    private double tutar;
    private String aciklama;
    private LocalDate tarih;
}