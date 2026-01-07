create schema if not exists ticket;

create table if not exists ticket.tickets (
                                              id uuid primary key,
                                              title varchar(160) not null,
    description text,
    severity int not null,
    priority varchar(16) not null,
    status varchar(32) not null,
    created_at timestamptz not null,
    updated_at timestamptz not null
    );

create index if not exists idx_tickets_status on ticket.tickets(status);
create index if not exists idx_tickets_priority on ticket.tickets(priority);
