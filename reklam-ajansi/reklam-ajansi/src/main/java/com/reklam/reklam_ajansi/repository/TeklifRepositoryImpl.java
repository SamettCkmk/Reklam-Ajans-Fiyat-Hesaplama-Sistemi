package com.reklam.reklam_ajansi.repository;

import com.reklam.reklam_ajansi.entitiy.Teklif;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class TeklifRepositoryImpl implements TeklifRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    @Transactional
    public Teklif save(Teklif teklif) {
        // Teklif ID'si primitive 'int' olduğu için null yerine 0 kontrolü yapıyoruz
        if (teklif.getTeklifId() == 0) {
            entityManager.persist(teklif);
            return teklif;
        } else {
            return entityManager.merge(teklif);
        }
    }

    @Override
    public Optional<Teklif> findById(Integer id) {
        Teklif teklif = entityManager.find(Teklif.class, id);
        return Optional.ofNullable(teklif);
    }

    @Override
    public List<Teklif> findAll() {
        return entityManager.createQuery("SELECT t FROM Teklif t", Teklif.class).getResultList();
    }
}