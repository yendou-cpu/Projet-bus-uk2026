package com.uk.paiement_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DemandePaiement {

    private String reservationId;
    private String utilisateurId;
    private int montantFcfa; 

}