package com.electromove.charging.platform.u202412124.charging.infrastructure.persistence.adapters;

import com.electromove.charging.platform.u202412124.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u202412124.charging.domain.repositories.ChargingSessionRepository;
import com.electromove.charging.platform.u202412124.charging.infrastructure.persistence.adapters.ChargingSessionPersistenceAssembler;
import com.electromove.charging.platform.u202412124.charging.infrastructure.persistence.repositories.ChargingSessionPersistenceRepository;
import com.electromove.charging.platform.u202412124.shared.infrastructure.events.DomainEventPublisher;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository adapter that bridges the charging session domain repository port with Spring Data JPA.
 *
 * @author Juan Diego Flores Rios
 */
@Repository
public class ChargingSessionRepositoryImpl implements ChargingSessionRepository {

    private final ChargingSessionPersistenceRepository chargingSessionPersistenceRepository;
    private final DomainEventPublisher domainEventPublisher;

    public ChargingSessionRepositoryImpl(
            ChargingSessionPersistenceRepository chargingSessionPersistenceRepository,
            DomainEventPublisher domainEventPublisher) {
        this.chargingSessionPersistenceRepository = chargingSessionPersistenceRepository;
        this.domainEventPublisher = domainEventPublisher;
    }

    @Override
    public Optional<ChargingSession> findById(Long id) {
        return chargingSessionPersistenceRepository.findById(id)
                .map(ChargingSessionPersistenceAssembler::toDomainFromPersistence);
    }

    /**
     * Saves a charging session. When the session is new, the {@code ChargingSessionCreatedEvent}
     * is registered and published synchronously once the generated identifier is available,
     * before the transaction is committed.
     *
     * @param chargingSession the charging session aggregate
     * @return the saved charging session
     */
    @Override
    public ChargingSession save(ChargingSession chargingSession) {
        boolean isNew = chargingSession.getId() == null;
        var savedEntity = chargingSessionPersistenceRepository.save(
                ChargingSessionPersistenceAssembler.toPersistenceFromDomain(chargingSession));
        var savedChargingSession = ChargingSessionPersistenceAssembler.toDomainFromPersistence(savedEntity);
        if (isNew) {
            savedChargingSession.onCreated();
            domainEventPublisher.publishAndClearEvents(savedChargingSession);
        }
        return savedChargingSession;
    }
}
