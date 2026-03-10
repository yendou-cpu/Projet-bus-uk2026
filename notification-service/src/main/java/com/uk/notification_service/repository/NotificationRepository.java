package com.uk.notification_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uk.notification_service.model.Notification;

public interface NotificationRepository extends JpaRepository<Notification, String> {

}
