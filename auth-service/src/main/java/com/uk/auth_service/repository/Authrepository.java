package com.uk.auth_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.uk.auth_service.model.Utilisateur;

@Repository
public interface Authrepository extends JpaRepository<Utilisateur, String> {

    // Utilisé par Service_auth pour la connexion
    Optional<Utilisateur> findByEmail(String email);

}