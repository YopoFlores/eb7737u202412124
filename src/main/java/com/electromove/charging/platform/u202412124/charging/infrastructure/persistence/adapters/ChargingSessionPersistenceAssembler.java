package com.electromove.charging.platform.u202412124.charging.infrastructure.persistence.adapters;

import com.electromove.charging.platform.u202412124.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u202412124.charging.infrastructure.persistence.entities.ChargingSessionPersistenceEntity;
import com.electromove.charging.platform.u202412124.shared.domain.model.valueobjects.Energy;
import com.electromove.charging.platform.u202412124.shared.infrastructure.persistence.jpa.embeddables.EnergyEmbeddable;

/**
 * Static assembler between charging session domain and persistence representations.
 *
 * @author Juan Diego Flores Rios
 */
public final class ChargingSessionPersistenceAssembler {

    private ChargingSessionPersistenceAssembler() {
    }

    public static ChargingSession toDomainFromPersistence(ChargingSessionPersistenceEntity entity) {
        if (entity == null) return null;
        return ChargingSession.reconstitute(
                entity.getId(),
                entity.getStationId(),
                entity.getVehiclePlate(),
                new Energy(entity.getRequestedEnergy().getAmount(), entity.getRequestedEnergy().getUnit()),
                entity.getSessionStatus(),
                entity.getRequestedAt());
    }

    public static ChargingSessionPersistenceEntity toPersistenceFromDomain(ChargingSession chargingSession) {
        if (chargingSession == null) return null;
        var entity = new ChargingSessionPersistenceEntity();
        // Only set ID if the charging session is being updated (has a non-null ID)
        // For new charging sessions, leave ID null to allow JPA to generate it
        if (chargingSession.getId() != null) {
            entity.setId(chargingSession.getId());
        }
        entity.setStationId(chargingSession.getStationId());
        entity.setVehiclePlate(chargingSession.getVehiclePlate());
        entity.setRequestedEnergy(new EnergyEmbeddable(
                chargingSession.getRequestedEnergy().amount(),
                chargingSession.getRequestedEnergy().unit()));
        entity.setSessionStatus(chargingSession.getSessionStatus());
        entity.setRequestedAt(chargingSession.getRequestedAt());
        return entity;
    }
}
