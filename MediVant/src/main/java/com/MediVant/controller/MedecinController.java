package com.MediVant.controller;

import com.MediVant.model.Medecin;
import com.MediVant.service.MedecinService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
// import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/medecins")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class MedecinController {

    // Make it final so @RequiredArgsConstructor generates a constructor for DI
    private final MedecinService medecinService;
    @GetMapping("/search")
    public ResponseEntity<Medecin> findByCin(@RequestParam String cin) {
        return medecinService.findByCin(cin.trim())
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<Medecin> getAll() {
        return medecinService.getAllMedecins();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Medecin> getOne(@PathVariable Long id) {
        return medecinService.getMedecinById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // @PreAuthorize("hasRole('SECRETAIRE')")
    @PostMapping
    public ResponseEntity<Medecin> create(@Valid @RequestBody Medecin body) {
        Medecin saved = medecinService.saveMedecin(body);
        return ResponseEntity
                .created(URI.create("/api/medecins/" + saved.getId()))
                .body(saved);
    }

    // @PreAuthorize("hasRole('SECRETAIRE')")
    @PutMapping("/{id}")
    public ResponseEntity<Medecin> update(@PathVariable Long id, @Valid @RequestBody Medecin details) {
        return medecinService.getMedecinById(id)
                .map(existing -> {
                    details.setId(id); // enforce path ID
                    Medecin updated = medecinService.saveMedecin(details);
                    return ResponseEntity.ok(updated);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // @PreAuthorize("hasRole('SECRETAIRE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return medecinService.getMedecinById(id)
                .map(m -> {
                    medecinService.deleteMedecinById(id);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElseGet(() -> ResponseEntity.notFound().<Void>build());
    }

}