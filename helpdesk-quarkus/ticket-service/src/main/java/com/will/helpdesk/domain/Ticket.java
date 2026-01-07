package com.will.helpdesk.domain;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "tickets", schema = "ticket")
public class Ticket extends PanacheEntityBase {

    @Id
    public UUID id;

    @Column(nullable = false, length = 160)
    public String title;

    @Column(columnDefinition = "text")
    public String description;

    @Column(nullable = false)
    public int severity;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 32)
    public TicketPriority priority;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 32)
    public TicketStatus status;

    @Column(name = "created_at", nullable = false)
    public OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    public OffsetDateTime updatedAt;
}
