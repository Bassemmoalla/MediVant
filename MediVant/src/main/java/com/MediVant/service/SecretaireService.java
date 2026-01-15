package com.MediVant.service;

import com.MediVant.model.Secretaire;
import com.MediVant.repository.SecretaireRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class SecretaireService {

    private final SecretaireRepository secretaireRepository;

    @Transactional(readOnly = true)
    public List<Secretaire> getAllSecretaires() {
        return secretaireRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Secretaire> getSecretaireById(Long id) {
        return secretaireRepository.findById(id);
    }

    public Secretaire saveSecretaire(Secretaire secretaire) {
        return secretaireRepository.save(secretaire);
    }

    public void deleteSecretaireById(Long id) {
        secretaireRepository.deleteById(id);
    }

    // Optional convenience finders if you need them elsewhere
    @Transactional(readOnly = true)
    public Optional<Secretaire> findByEmail(String email) {
        return secretaireRepository.findByEmail(email);
    }

    @Transactional(readOnly = true)
    public Optional<Secretaire> findByCin(String cin) {
        return secretaireRepository.findByCin(cin);
    }

    @Transactional(readOnly = true)
    public Optional<Secretaire> findByTlf(String tlf) {
        return secretaireRepository.findByTlf(tlf);
    }
}