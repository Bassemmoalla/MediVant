package com.MediVant.repository;

import com.MediVant.model.Rdv;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface RdvRepository extends JpaRepository<Rdv, Long> {
    List<Rdv> findByPatientId(Long patientId);
    List<Rdv> findByMedecinId(Long medecinId);
    List<Rdv> findByDateRdv(LocalDate dateRdv);
    boolean existsByMedecinIdAndDateRdvAndHeureRdv(Long medecinId, LocalDate dateRdv, LocalTime heureRdv);
}