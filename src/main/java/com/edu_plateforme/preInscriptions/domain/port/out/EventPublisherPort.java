package com.edu_plateforme.preInscriptions.domain.port.out;

public interface EventPublisherPort {
    void publishEvent(Object event);
}
