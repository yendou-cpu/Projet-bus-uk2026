package com.uk.paiement_service.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor // Requis par JPA pour instancier l'entité
@Table(name = "paiements")
public class Paiement {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String reservationId;

    private String utilisateurId; // Ajouté — setté par le service

    private int montantFcfa; // Renommé pour cohérence avec DemandePaiement et le service

    private String methode;

    private String statut;

    private LocalDateTime datePaiement; // Ajouté — setté par le service

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Paiement other = (Paiement) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Paiement [id=" + id + ", reservationId=" + reservationId + ", utilisateurId=" + utilisateurId
                + ", montantFcfa=" + montantFcfa + ", methode=" + methode + ", statut=" + statut
                + ", datePaiement=" + datePaiement + "]";
    }

}