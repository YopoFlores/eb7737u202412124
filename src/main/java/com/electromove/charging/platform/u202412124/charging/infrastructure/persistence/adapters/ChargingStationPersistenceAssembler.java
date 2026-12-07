package com.electromove.charging.platform.u202412124.charging.infrastructure.persistence.adapters;

import com.electromove.charging.platform.u202412124.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u202412124.charging.infrastructure.persistence.entities.ChargingStationPersistenceEntity;
import com.electromove.charging.platform.u202412124.shared.domain.model.valueobjects.Energy;
import com.electromove.charging.platform.u202412124.shared.infrastructure.persistence.jpa.embeddables.EnergyEmbeddable;

/**
 * Static assembler between charging station domain and persistence representations.
 *
 * @author Juan Diego Flores Rios
 */
public final class ChargingStationPersistenceAssembler {

    private ChargingStationPersistenceAssembler() {
    }

    public static ChargingStation toDomainFromPersistence(ChargingStationPersistenceEntity entity) {
        if (entity == null) return null;
        return ChargingStation.reconstitute(
                entity.getId(),
                entity.getStationCode(),
                entity.getLocationCode(),
                new Energy(entity.getAvailableEnergy().getAmount(), entity.getAvailableEnergy().getUnit()),
                entity.getActiveSessionId(),
                entity.getVersion());
    }

    /**
     * Converts the aggregate into a persistence entity, keeping the version read originally,
     * so the optimistic lock compares against the state the aggregate was loaded from.
     *
     * @param chargingStation the charging station aggregate
     * @return the persistence entity
     */
    public static ChargingStationPersistenceEntity toPersistenceFromDomain(ChargingStation chargingStation) {
        if (chargingStation == null) return null;
        var entity = new ChargingStationPersistenceEntity();
        // Only set ID if the charging station is being updated (has a non-null ID)
        // For new charging stations, leave ID null to allow JPA to generate it
        if (chargingStation.getId() != null) {
            entity.setId(chargingStation.getId());
        }
        entity.setVersion(chargingStation.getVersion());
        entity.setStationCode(chargingStation.getStationCode());
        entity.setLocationCode(chargingStation.getLocationCode());
        entity.setAvailableEnergy(new EnergyEmbeddable(
                chargingStation.getAvailableEnergy().amount(),
                chargingStation.getAvailableEnergy().unit()));
        entity.setActiveSessionId(chargingStation.getActiveSessionId());
        return entity;
    }
}
