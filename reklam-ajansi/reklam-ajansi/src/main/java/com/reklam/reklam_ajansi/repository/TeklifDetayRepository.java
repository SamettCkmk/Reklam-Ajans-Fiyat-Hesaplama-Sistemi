package com.reklam.reklam_ajansi.repository;

import com.reklam.reklam_ajansi.entitiy.TeklifDetay;
import java.util.List;

public interface TeklifDetayRepository {
    TeklifDetay save(TeklifDetay detay);
    List<TeklifDetay> findByTeklifId(Integer teklifId);
}