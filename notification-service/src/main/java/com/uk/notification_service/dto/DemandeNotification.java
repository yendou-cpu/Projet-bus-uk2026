package com.uk.notification_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DemandeNotification {

    private String utilisateurId;
    private String message;
    private String type;

}
