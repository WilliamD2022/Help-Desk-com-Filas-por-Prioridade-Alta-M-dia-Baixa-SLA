package com.will.helpdesk.api.dto;


import com.will.helpdesk.domain.TicketStatus;

public record UpdateStatusRequest(TicketStatus status) {}
