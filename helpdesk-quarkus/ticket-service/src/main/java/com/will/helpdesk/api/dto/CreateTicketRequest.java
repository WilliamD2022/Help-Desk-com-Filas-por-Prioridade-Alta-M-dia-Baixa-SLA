package com.will.helpdesk.api;

public record CreateTicketRequest(
        String title,
        String description,
        int severity
) {}
