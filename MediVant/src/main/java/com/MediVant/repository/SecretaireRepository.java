package com.MediVant.repository;

import com.MediVant.model.Secretaire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SecretaireRepository extends JpaRepository<Secretaire, Long> {
    Optional<Secretaire> findByEmail(String email);
    Optional<Secretaire> findByCin(String cin);
    Optional<Secretaire> findByTlf(String tlf);
}