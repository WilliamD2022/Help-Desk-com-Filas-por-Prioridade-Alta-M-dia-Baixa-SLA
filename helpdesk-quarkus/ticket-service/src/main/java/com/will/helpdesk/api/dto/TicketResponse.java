package com.will.helpdesk.api.dto;

import com.will.helpdesk.domain.TicketPriority;
import com.will.helpdesk.domain.TicketStatus;

import java.time.OffsetDateTime;
import java.util.UUID;

public record TicketResponse(
        UUID id,
        String title,
        String description,
        int severity,
        TicketPriority priority,
        TicketStatus status,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt
) {}