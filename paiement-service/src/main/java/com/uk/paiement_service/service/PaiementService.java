package com.uk.paiement_service.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.uk.paiement_service.dto.DemandePaiement;
import com.uk.paiement_service.model.Paiement;
import com.uk.paiement_service.repository.PaiementRepository;

@Service
public class PaiementService {

    private final PaiementRepository paiementRepository;

    public PaiementService(PaiementRepository paiementRepository) {
        this.paiementRepository = paiementRepository;
    }

    public Paiement effectuerPaiement(DemandePaiement demande) {
        Paiement paiement = new Paiement();
        paiement.setReservationId(demande.getReservationId());
        paiement.setUtilisateurId(demande.getUtilisateurId());
        paiement.setMontantFcfa(demande.getMontantFcfa());
        paiement.setDatePaiement(LocalDateTime.now());
        paiement.setStatut("VALIDE");
        return paiementRepository.save(paiement);
    }

}