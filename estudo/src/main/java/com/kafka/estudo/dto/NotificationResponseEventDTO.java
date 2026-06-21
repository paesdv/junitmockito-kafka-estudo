package com.kafka.estudo.dto;

import com.kafka.estudo.enums.NotificationStatus;
import com.kafka.estudo.enums.NotificationType;
import com.kafka.estudo.model.Notification;

import java.time.LocalDateTime;
import java.util.UUID;

public record NotificationResponseEventDTO(UUID id, UUID userId, NotificationType type, String title, String message, NotificationStatus status, Boolean read,  LocalDateTime createdAt) {

    public static NotificationResponseEventDTO toResponse(Notification notification) {
        return new NotificationResponseEventDTO(
                notification.getId(),
                notification.getUserId(),
                notification.getType(),
                notification.getTitle(),
                notification.getMessage(),
                notification.getStatus(),
                notification.getRead(),
                notification.getCreatedAt()
        );
    }

}
