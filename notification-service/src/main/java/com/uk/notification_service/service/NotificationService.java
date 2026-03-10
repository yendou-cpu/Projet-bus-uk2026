package com.uk.notification_service.service;

import org.springframework.stereotype.Service;

import com.uk.notification_service.dto.DemandeNotification;
import com.uk.notification_service.model.Notification;
import com.uk.notification_service.repository.NotificationRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public Notification envoyerNotification(DemandeNotification demande) {
        Notification notification = new Notification();
        notification.setUtilisateurId(demande.getUtilisateurId());
        notification.setMessage(demande.getMessage());
        notification.setType(demande.getType());

        System.out.println("[NOTIFICATION " + demande.getType() + "] → " + demande.getMessage());

        notification.setStatut("ENVOYEE");

        return notificationRepository.save(notification);
    }

}