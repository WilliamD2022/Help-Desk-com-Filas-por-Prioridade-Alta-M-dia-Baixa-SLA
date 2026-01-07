package com.will.helpdesk.messaging;


import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;

@ApplicationScoped
public class TicketEventProducer {

    @Channel("TicketC-reated")
    Emitter<TicketCreatedEvent> emitter;

    public void publish(TicketCreatedEvent event) {
        emitter.send(event);
    }
}

