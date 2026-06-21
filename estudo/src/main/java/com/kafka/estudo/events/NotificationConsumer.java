package com.kafka.estudo.events;

import com.kafka.estudo.dto.NotificationEvent;
import com.kafka.estudo.model.Notification;
import com.kafka.estudo.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class NotificationConsumer {

    private final NotificationService notificationService;

    @KafkaListener(topics = "notifications", groupId = "notification-group")
    public void consume(NotificationEvent event) {
        Notification notification = notificationService.registerEvent(event);
        notificationService.send(notification, event.email());
    }
}
