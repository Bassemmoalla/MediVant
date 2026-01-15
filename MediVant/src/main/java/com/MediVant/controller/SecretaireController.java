package com.MediVant.controller;

import com.MediVant.model.Secretaire;
import com.MediVant.service.SecretaireService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
// import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/secretaires")
@CrossOrigin(origins = "http://localhost:3000") // TIP: externalize to config if you have multiple frontends
@RequiredArgsConstructor
public class SecretaireController {

    // Make it final so @RequiredArgsConstructor generates a constructor for DI
    private final SecretaireService secretaireService;
    @GetMapping("/search")
    public ResponseEntity<Secretaire> findByCin(@RequestParam String cin) {
        return secretaireService.findByCin(cin.trim())
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<Secretaire> all() {
        return secretaireService.getAllSecretaires();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Secretaire> one(@PathVariable Long id) {
        return secretaireService.getSecretaireById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<Secretaire> create(@Valid @RequestBody Secretaire body) {
        Secretaire saved = secretaireService.saveSecretaire(body);
        return ResponseEntity
                .created(URI.create("/api/secretaires/" + saved.getId()))
                .body(saved);
    }

    // @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<Secretaire> update(@PathVariable Long id, @Valid @RequestBody Secretaire details) {
        return secretaireService.getSecretaireById(id)
                .map(existing -> {
                    // enforce path ID
                    details.setId(id);
                    Secretaire updated = secretaireService.saveSecretaire(details);
                    return ResponseEntity.ok(updated);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return secretaireService.getSecretaireById(id)
                .map(s -> {
                    secretaireService.deleteSecretaireById(id);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElseGet(() -> ResponseEntity.notFound().<Void>build());
    }

}