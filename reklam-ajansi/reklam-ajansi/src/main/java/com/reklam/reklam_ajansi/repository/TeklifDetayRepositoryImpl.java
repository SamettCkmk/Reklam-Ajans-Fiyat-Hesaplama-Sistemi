package com.reklam.reklam_ajansi.repository;

import com.reklam.reklam_ajansi.entitiy.TeklifDetay;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class TeklifDetayRepositoryImpl implements TeklifDetayRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    @Transactional
    public TeklifDetay save(TeklifDetay detay) {
        // DÜZELTİLEN KISIM: int tipi null olamayacağı için sadece 0 kontrolü yapıyoruz
        if (detay.getDetayId() == 0) {
            entityManager.persist(detay);
            return detay;
        } else {
            return entityManager.merge(detay);
        }
    }

    @Override
    public List<TeklifDetay> findByTeklifId(Integer teklifId) {
        return entityManager.createQuery(
            "SELECT d FROM TeklifDetay d WHERE d.teklif.teklifId = :tId", TeklifDetay.class)
            .setParameter("tId", teklifId)
            .getResultList();
    }
}