package com.electromove.charging.platform.u202412124.charging.infrastructure.persistence.adapters;

import com.electromove.charging.platform.u202412124.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u202412124.charging.domain.repositories.ChargingStationRepository;
import com.electromove.charging.platform.u202412124.charging.infrastructure.persistence.adapters.ChargingStationPersistenceAssembler;
import com.electromove.charging.platform.u202412124.charging.infrastructure.persistence.repositories.ChargingStationPersistenceRepository;
import com.electromove.charging.platform.u202412124.shared.infrastructure.events.DomainEventPublisher;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository adapter that bridges the charging station domain repository port with Spring Data JPA.
 *
 * @author Juan Diego Flores Rios
 */
@Repository
public class ChargingStationRepositoryImpl implements ChargingStationRepository {

    private final ChargingStationPersistenceRepository chargingStationPersistenceRepository;
    private final DomainEventPublisher domainEventPublisher;

    public ChargingStationRepositoryImpl(
            ChargingStationPersistenceRepository chargingStationPersistenceRepository,
            DomainEventPublisher domainEventPublisher) {
        this.chargingStationPersistenceRepository = chargingStationPersistenceRepository;
        this.domainEventPublisher = domainEventPublisher;
    }

    @Override
    public Optional<ChargingStation> findById(Long id) {
        return chargingStationPersistenceRepository.findById(id)
                .map(ChargingStationPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public List<ChargingStation> findAll() {
        return chargingStationPersistenceRepository.findAll().stream()
                .map(ChargingStationPersistenceAssembler::toDomainFromPersistence)
                .toList();
    }

    /**
     * Saves a charging station keeping the version read originally by the aggregate.
     * The change is flushed immediately so a concurrent modification is detected inside
     * the current transaction.
     *
     * @param chargingStation the charging station aggregate
     * @return the saved charging station
     * @throws ObjectOptimisticLockingFailureException if another transaction modified the station
     */
    @Override
    public ChargingStation save(ChargingStation chargingStation) {
        var saved = chargingStationPersistenceRepository.saveAndFlush(
                ChargingStationPersistenceAssembler.toPersistenceFromDomain(chargingStation));
        var savedChargingStation = ChargingStationPersistenceAssembler.toDomainFromPersistence(saved);
        domainEventPublisher.publishAndClearEvents(chargingStation);
        return savedChargingStation;
    }

    @Override
    public long count() {
        return chargingStationPersistenceRepository.count();
    }
}
