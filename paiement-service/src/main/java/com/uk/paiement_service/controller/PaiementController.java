package com.uk.paiement_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.uk.paiement_service.dto.DemandePaiement;
import com.uk.paiement_service.model.Paiement;
import com.uk.paiement_service.service.PaiementService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/paiements")
@RequiredArgsConstructor
public class PaiementController {

    private final PaiementService paiementService;

    @PostMapping
    public ResponseEntity<Paiement> payer(@RequestBody DemandePaiement demande) {
        Paiement paiement = paiementService.effectuerPaiement(demande);
        return ResponseEntity.ok(paiement);
    }

}