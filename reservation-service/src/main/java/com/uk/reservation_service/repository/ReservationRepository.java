package com.uk.reservation_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.uk.reservation_service.model.Reservation;

public interface ReservationRepository extends JpaRepository<Reservation, String> {
    
    // Cette ligne permet à Spring de générer la requête SQL correspondante
    boolean existsByTrajetIdAndNumeroSiege(String trajetId, int numeroSiege);
}