package com.kafka.estudo.controller;

import com.kafka.estudo.dto.NotificationEvent;
import com.kafka.estudo.dto.NotificationResponseEventDTO;
import com.kafka.estudo.model.Notification;
import com.kafka.estudo.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/events")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping("/register")
    public ResponseEntity<NotificationResponseEventDTO> registerEvent(@RequestBody NotificationEvent event) {
        Notification notification = notificationService.registerEvent(event);
        return ResponseEntity.ok(NotificationResponseEventDTO.toResponse(notification));
    }

}
