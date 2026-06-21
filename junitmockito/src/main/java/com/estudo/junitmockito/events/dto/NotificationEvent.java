package com.estudo.junitmockito.events.dto;

import java.util.UUID;

public record NotificationEvent(UUID userId, String email, String title, String message) {
}
