package com.kafka.estudo.dto;

import com.kafka.estudo.model.Notification;

import java.util.UUID;

public record NotificationEvent(UUID userId, String email, String title, String message) {



}
