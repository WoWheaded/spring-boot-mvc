package org.example.springbootmvc.exception;

import java.time.LocalDateTime;

public record ServerMessageError(
        String message,
        String detailedMessage,
        LocalDateTime erTime
) {
}
