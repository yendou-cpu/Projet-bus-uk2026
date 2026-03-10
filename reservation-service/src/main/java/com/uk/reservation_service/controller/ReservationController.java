package com.uk.reservation_service.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import com.uk.reservation_service.dto.DemandeReservation;
import com.uk.reservation_service.model.Reservation;

import com.uk.reservation_service.service.ReservationService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {


    private final ReservationService reservationService;

    @PostMapping
    
    public ResponseEntity<Reservation> creer(@RequestBody DemandeReservation demande) {
        Reservation nouvelleReservation = reservationService.creerReservation(demande);
        return ResponseEntity.status(201).body(nouvelleReservation);
    }
}