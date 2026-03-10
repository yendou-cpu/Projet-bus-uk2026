package com.uk.reservation_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.uk.reservation_service.model.Trajet;
import com.uk.reservation_service.repository.TrajetRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TrajetService {

    private final TrajetRepository trajetRepository;

    public Trajet creerTrajet(Trajet trajet){
        return trajetRepository.save(trajet);
    }

    public List<Trajet> listeTrajets(){
        return trajetRepository.findAll();
    }

    public Trajet trouverParId(String id){
        return trajetRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Trjet introuvable: " + id)  );
    }

}
