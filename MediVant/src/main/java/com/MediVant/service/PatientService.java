package com.MediVant.service;

import com.MediVant.model.Patient;
import com.MediVant.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class PatientService {

    private final PatientRepository patientRepository;

    @Transactional(readOnly = true)
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Patient> getPatientById(Long id) {
        return patientRepository.findById(id);
    }

    public Patient savePatient(Patient patient) {
        // Optional uniqueness checks:
        // checkUniqueEmail(patient);
        // checkUniqueCin(patient);
        return patientRepository.save(patient);
    }

    public void deletePatientById(Long id) {
        patientRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Patient> findByEmail(String email) {
        return patientRepository.findByEmail(email);
    }

    @Transactional(readOnly = true)
    public Optional<Patient> findByCin(String cin) {
        return patientRepository.findByCin(cin);
    }

    // Example of uniqueness checks (uncomment if needed)
    /*
    private void checkUniqueEmail(Patient patient) {
        patientRepository.findByEmail(patient.getEmail())
                .filter(existing -> !existing.getId().equals(patient.getId()))
                .ifPresent(p -> {
                    throw new IllegalStateException("Email already exists");
                });
    }

    private void checkUniqueCin(Patient patient) {
        patientRepository.findByCin(patient.getCin())
                .filter(existing -> !existing.getId().equals(patient.getId()))
                .ifPresent(p -> {
                    throw new IllegalStateException("CIN already exists");
                });
    }
    */
}