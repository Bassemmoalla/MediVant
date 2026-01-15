package com.MediVant.controller;

import com.MediVant.model.Patient;
import com.MediVant.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
// import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/patients")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class PatientController {

    // Make it final so Lombok generates a constructor and Spring injects it
    private final PatientService patientService;
    @GetMapping("/search")
    public ResponseEntity<Patient> findByCin(@RequestParam String cin) {
        return patientService.findByCin(cin.trim())
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<Patient> getAllPatients() {
        return patientService.getAllPatients();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Patient> getPatient(@PathVariable Long id) {
        return patientService.getPatientById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // @PreAuthorize("hasRole('SECRETAIRE')")
    @PostMapping
    public ResponseEntity<Patient> createPatient(@Valid @RequestBody Patient patient) {
        Patient saved = patientService.savePatient(patient);
        return ResponseEntity
                .created(URI.create("/api/patients/" + saved.getId()))
                .body(saved);
    }

    // @PreAuthorize("hasRole('SECRETAIRE')")
    @PutMapping("/{id}")
    public ResponseEntity<Patient> updatePatient(@PathVariable Long id, @Valid @RequestBody Patient details) {
        return patientService.getPatientById(id)
                .map(existing -> {
                    details.setId(id); // enforce path ID
                    Patient updated = patientService.savePatient(details);
                    return ResponseEntity.ok(updated);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // @PreAuthorize("hasRole('SECRETAIRE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable Long id) {
        return patientService.getPatientById(id)
                .map(p -> {
                    patientService.deletePatientById(id);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElseGet(() -> ResponseEntity.notFound().<Void>build());
    }

}