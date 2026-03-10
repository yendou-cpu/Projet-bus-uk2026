package com.uk.reservation_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.uk.reservation_service.model.Trajet;

@Repository
public interface TrajetRepository extends JpaRepository <Trajet, String> {

    List<Trajet> findByvilleDepartAndVilleArrivee( String villeDepart, String villeArrivee);

}
