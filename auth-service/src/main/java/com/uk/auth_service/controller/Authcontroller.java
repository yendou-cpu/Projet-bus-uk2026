package com.uk.auth_service.controller;

import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.uk.auth_service.model.Utilisateur;
import com.uk.auth_service.repository.Authrepository;
import com.uk.auth_service.service.Service_auth;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/utilisateurs")
@RequiredArgsConstructor
public class Authcontroller {

    private final Service_auth serviceAuth;
    private final Authrepository authrepository;

    // Créer un utilisateur
    @PostMapping("/inscription")
    public ResponseEntity<Utilisateur> inscrire(@RequestBody Utilisateur utilisateur) {
        Utilisateur saved = serviceAuth.creerUtilisateur(utilisateur);
        return ResponseEntity.ok(saved);
    }

    // Connexion utilisateur
    @PostMapping("/connexion")
    public ResponseEntity<Utilisateur> connecter(@RequestBody Utilisateur utilisateur) {
        Optional<Utilisateur> result = serviceAuth.connectionUtilisateur(
            utilisateur.getEmail(),
            utilisateur.getMotDePasse()
        );
        return result.map(ResponseEntity::ok)
                     .orElse(ResponseEntity.status(401).build());
    }

    // Vérifier si un utilisateur existe — appelé par reservation-service
    @GetMapping("/existe/{id}")
    public ResponseEntity<Boolean> utilisateurExiste(@PathVariable String id) {
        boolean existe = authrepository.existsById(id);
        return ResponseEntity.ok(existe);
    }

    // Récupérer un utilisateur par ID
    @GetMapping("/{id}")
    public ResponseEntity<Utilisateur> getById(@PathVariable String id) {
        return authrepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

}