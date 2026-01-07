package com.will.helpdesk.api.dto;

public record CreateTicketRequest(
        String title,
        String description,
        int severity
) {}
