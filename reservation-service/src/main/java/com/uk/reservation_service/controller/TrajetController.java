package com.uk.reservation_service.controller;

import org.springframework.web.bind.annotation.*; 
import org.springframework.http.ResponseEntity;
import com.uk.reservation_service.model.Trajet;
import com.uk.reservation_service.service.TrajetService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/trajets")
@RequiredArgsConstructor
public class TrajetController {

    private final TrajetService trajetService;

    // Créer un trajet
    @PostMapping 
    public ResponseEntity<Trajet> create(@RequestBody Trajet trajet){
        return ResponseEntity.ok(trajetService.creerTrajet(trajet));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Trajet> trouver(@PathVariable String id) {
        Trajet trajet = trajetService.trouverParId(id);
        if (trajet != null) {
            return ResponseEntity.ok(trajet);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}