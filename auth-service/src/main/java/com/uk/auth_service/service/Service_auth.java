package com.uk.auth_service.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.uk.auth_service.model.Utilisateur;
import com.uk.auth_service.repository.Authrepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class Service_auth {

    private final Authrepository authrepository;

    public Utilisateur creerUtilisateur(Utilisateur utilisateur) {
        return authrepository.save(utilisateur);
    }

    public Optional<Utilisateur> connectionUtilisateur(String email, String motDePasse) {
        return authrepository.findByEmail(email)
                .filter(u -> u.getMotDePasse().equals(motDePasse));
    }

}