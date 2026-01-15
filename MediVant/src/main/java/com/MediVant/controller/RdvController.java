package com.MediVant.controller;

import com.MediVant.model.Rdv;
import com.MediVant.service.RdvService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
// import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/rdv")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class RdvController {

    // Make it final so Lombok generates a constructor and Spring injects it
    private final RdvService rdvService;

    @GetMapping
    public List<Rdv> all() {
        return rdvService.getAllRdvs();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Rdv> one(@PathVariable Long id) {
        return rdvService.getRdvById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // @PreAuthorize("hasRole('SECRETAIRE')")
    @PostMapping
    public ResponseEntity<Rdv> create(@Valid @RequestBody Rdv body) {
        Rdv saved = rdvService.saveRdv(body);
        return ResponseEntity
                .created(URI.create("/api/rdv/" + saved.getId()))
                .body(saved);
    }

    // @PreAuthorize("hasRole('SECRETAIRE')")
    @PutMapping("/{id}")
    public ResponseEntity<Rdv> update(@PathVariable Long id, @Valid @RequestBody Rdv details) {
        return rdvService.getRdvById(id)
                .map(existing -> {
                    details.setId(id); // enforce path ID
                    Rdv updated = rdvService.saveRdv(details);
                    return ResponseEntity.ok(updated);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // @PreAuthorize("hasRole('SECRETAIRE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return rdvService.getRdvById(id)
                .map(existing -> {
                    rdvService.deleteRdvById(id);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElseGet(() -> ResponseEntity.notFound().<Void>build());
    }
}