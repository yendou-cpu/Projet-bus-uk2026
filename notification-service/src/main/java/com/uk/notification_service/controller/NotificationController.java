package com.uk.notification_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.uk.notification_service.dto.DemandeNotification;
import com.uk.notification_service.model.Notification;
import com.uk.notification_service.service.NotificationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping
    public ResponseEntity<Notification> envoyer(@RequestBody DemandeNotification demande) {
        Notification notification = notificationService.envoyerNotification(demande);
        return ResponseEntity.ok(notification);
    }

}