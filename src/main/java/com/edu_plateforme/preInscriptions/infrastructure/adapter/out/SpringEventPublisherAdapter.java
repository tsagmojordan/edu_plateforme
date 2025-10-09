package com.edu_plateforme.preInscriptions.infrastructure.adapter.out;

import com.edu_plateforme.preInscriptions.domain.port.out.EventPublisherPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class SpringEventPublisherAdapter implements EventPublisherPort {

    private final ApplicationEventPublisher publisher;

    public SpringEventPublisherAdapter(ApplicationEventPublisher publisher) {
        this.publisher = publisher;
    }
    @Override
    public void publishEvent(Object event) {
        publisher.publishEvent(event);
        log.info("Event published: {}", event);
    }
}
