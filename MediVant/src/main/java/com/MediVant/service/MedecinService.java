package com.MediVant.service;

import com.MediVant.model.Medecin;
import com.MediVant.repository.MedecinRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class MedecinService {

    private final MedecinRepository medecinRepository;

    @Transactional(readOnly = true)
    public List<Medecin> getAllMedecins() {
        return medecinRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Medecin> getMedecinById(Long id) {
        return medecinRepository.findById(id);
    }

    public Medecin saveMedecin(Medecin medecin) {
        // If you later want to block duplicates (email/cin/tlf), add checks here before save.
        return medecinRepository.save(medecin);
    }

    public void deleteMedecinById(Long id) {
        medecinRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Medecin> findByEmail(String email) {
        return medecinRepository.findByEmail(email);
    }

    @Transactional(readOnly = true)
    public Optional<Medecin> findByCin(String cin) {
        return medecinRepository.findByCin(cin);
    }

    @Transactional(readOnly = true)
    public Optional<Medecin> findByTlf(String tlf) {
        return medecinRepository.findByTlf(tlf);
    }
}