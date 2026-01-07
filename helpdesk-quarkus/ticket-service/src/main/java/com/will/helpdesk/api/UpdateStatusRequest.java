package com.will.helpdesk.api;


import com.will.helpdesk.domain.TicketStatus;

public record UpdateStatusRequest(TicketStatus status) {}
