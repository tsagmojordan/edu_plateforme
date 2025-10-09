package com.edu_plateforme.shared;

public record PreInscriptionNotificationEvent(
        String preInscriptionReference, String userId, String message, String createdAt
) {
}
