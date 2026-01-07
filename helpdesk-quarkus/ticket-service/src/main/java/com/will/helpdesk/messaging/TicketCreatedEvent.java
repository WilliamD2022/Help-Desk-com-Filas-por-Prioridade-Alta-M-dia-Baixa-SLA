package com.will.helpdesk.messaging;

import java.time.Instant;
import java.util.UUID;

public record TicketCreatedEvent(

        UUID ticketId,
        String severity,
        String subject,
        Instant createdAt,
        String correlationId

) {
}
