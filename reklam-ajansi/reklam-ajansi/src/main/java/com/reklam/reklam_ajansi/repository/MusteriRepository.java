package com.reklam.reklam_ajansi.repository;

import com.reklam.reklam_ajansi.entitiy.Musteri;
import java.util.List;
import java.util.Optional;

public interface MusteriRepository {
    Musteri save(Musteri musteri);
    List<Musteri> findAll();
    Optional<Musteri> findById(Integer id);
}