package com.MediVant.service;

import com.MediVant.model.Rdv;
import com.MediVant.repository.RdvRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class RdvService {

    private final RdvRepository rdvRepository;

    @Transactional(readOnly = true)
    public List<Rdv> getAllRdvs() {
        return rdvRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Rdv> getRdvById(Long id) {
        return rdvRepository.findById(id);
    }

    public Rdv saveRdv(Rdv rdv) {
        // Optional: enforce no double-booking for the same medecin/date/time
        // if (rdv.getMedecin() != null && rdv.getMedecin().getId() != null
        //     && rdvRepository.existsByMedecinIdAndDateRdvAndHeureRdv(
        //          rdv.getMedecin().getId(), rdv.getDateRdv(), rdv.getHeureRdv())) {
        //     throw new IllegalStateException("Le médecin est déjà réservé à cet horaire.");
        // }
        return rdvRepository.save(rdv);
    }

    public void deleteRdvById(Long id) {
        rdvRepository.deleteById(id);
    }

    // Convenience queries
    @Transactional(readOnly = true)
    public List<Rdv> getRdvsByPatient(Long patientId) {
        return rdvRepository.findByPatientId(patientId);
    }

    @Transactional(readOnly = true)
    public List<Rdv> getRdvsByMedecin(Long medecinId) {
        return rdvRepository.findByMedecinId(medecinId);
    }

    @Transactional(readOnly = true)
    public List<Rdv> getRdvsByDate(LocalDate date) {
        return rdvRepository.findByDateRdv(date);
    }

    @Transactional(readOnly = true)
    public boolean isMedecinAvailable(Long medecinId, LocalDate date, LocalTime time) {
        return !rdvRepository.existsByMedecinIdAndDateRdvAndHeureRdv(medecinId, date, time);
    }
}