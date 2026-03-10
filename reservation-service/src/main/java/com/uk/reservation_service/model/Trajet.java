package com.uk.reservation_service.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "trajet")
public class Trajet {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String villeDepart;
    private String villeArrivee;
    private String dateDepart;
    private int nombreSiegesTotal;
    private int prixFcfa;
}