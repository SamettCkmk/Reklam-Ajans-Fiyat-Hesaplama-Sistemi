package com.reklam.reklam_ajansi.repository;

import com.reklam.reklam_ajansi.entitiy.Teklif;
import java.util.List;
import java.util.Optional;

public interface TeklifRepository {
    Teklif save(Teklif teklif);
    Optional<Teklif> findById(Integer id);
    List<Teklif> findAll();
}