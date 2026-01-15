package com.MediVant.repository;

import com.MediVant.model.Medecin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MedecinRepository extends JpaRepository<Medecin, Long> {
    Optional<Medecin> findByEmail(String email);
    Optional<Medecin> findByCin(String cin);
    Optional<Medecin> findByTlf(String tlf); // optional but useful since tlf is unique
}