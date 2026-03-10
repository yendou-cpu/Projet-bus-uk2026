package com.uk.reservation_service.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class DemandeReservation {

    private String utilisateurId;
    private String trajetId;
    private int numeroSiege;
}