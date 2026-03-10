package com.uk.reservation_service.service;

import org.springframework.stereotype.Service;
import com.uk.reservation_service.client.AuthClient;

import com.uk.reservation_service.model.Reservation;
import com.uk.reservation_service.model.Trajet;
import com.uk.reservation_service.dto.DemandeReservation;
import com.uk.reservation_service.repository.ReservationRepository;
import com.uk.reservation_service.repository.TrajetRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final TrajetRepository trajetRepository;
    private final AuthClient authClient;

    public Reservation creerReservation(DemandeReservation demande) {

        // 1. Validation de l'utilisateur (appel inter-microservices)
        if (!authClient.utilisateurExiste(demande.getUtilisateurId())) {
            throw new RuntimeException("Utilisateur introuvable");
        }

        // 2. Vérification du trajet
        Trajet trajet = trajetRepository.findById(demande.getTrajetId())
                .orElseThrow(() -> new RuntimeException("Trajet introuvable"));

        // 3. Validation du numéro de siège
        if (demande.getNumeroSiege() < 1 || demande.getNumeroSiege() > trajet.getNombreSiegesTotal()) {
            throw new RuntimeException(
                "Numéro de siège invalide (1 à " + trajet.getNombreSiegesTotal() + ")"
            );
        }

        // 4. Vérification de la disponibilité du siège
        boolean siegeOccupe = reservationRepository.existsByTrajetIdAndNumeroSiege(
            demande.getTrajetId(),
            demande.getNumeroSiege()
        );

        if (siegeOccupe) {
            throw new RuntimeException("Siège déjà réservé");
        }

        // 5. Création et enregistrement
        Reservation reservation = new Reservation();
        reservation.setUtilisateurId(demande.getUtilisateurId());
        reservation.setTrajetId(demande.getTrajetId());
        reservation.setNumeroSiege(demande.getNumeroSiege());
        reservation.setStatut("EN_ATTENTE");
        return reservationRepository.save(reservation);
    }
}