package com.reklam.reklam_ajansi.repository;

import com.reklam.reklam_ajansi.entitiy.Musteri;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

// Spring'e buranın bir veritabanı katmanı olduğunu söylüyoruz
@Repository 
public class MusteriRepositoryImpl implements MusteriRepository {

    // Veritabanı ile konuşmamızı sağlayan asıl JPA nesnesi (Spring Boot bizim için üretiyor)
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    @Transactional // Veritabanına veri yazılacağı için bu işlemi bir 'Transaction' (İşlem) içine alıyoruz
    public Musteri save(Musteri musteri) {
        // Eğer ID 0 veya null ise bu yeni bir kayıttır (INSERT)
        if (musteri.getMusteriId() == 0) {
            entityManager.persist(musteri);
            return musteri;
        } else {
            // Eğer ID varsa, mevcut kaydı günceller (UPDATE)
            return entityManager.merge(musteri);
        }
    }

    @Override
    public List<Musteri> findAll() {
        // Kendi JPQL (Java Persistence Query Language) sorgumuzu yazıyoruz
        return entityManager.createQuery("SELECT m FROM Musteri m", Musteri.class).getResultList();
    }

    @Override
    public Optional<Musteri> findById(Integer id) {
        // EntityManager'ın find metodu ile doğrudan ID'ye göre arama yapıyoruz
        Musteri musteri = entityManager.find(Musteri.class, id);
        return Optional.ofNullable(musteri); // Null olma ihtimaline karşı Optional ile sarıyoruz
    }
}