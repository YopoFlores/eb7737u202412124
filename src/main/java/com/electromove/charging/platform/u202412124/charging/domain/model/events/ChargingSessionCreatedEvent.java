package com.electromove.charging.platform.u202412124.charging.domain.model.events;

import com.electromove.charging.platform.u202412124.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u202412124.shared.domain.model.valueobjects.Energy;

import java.time.LocalDateTime;

/**
 * Domain event published when a new {@link ChargingSession} is registered, once its identifier
 * is generated and before the transaction is committed.
 *
 * @param stationId       The identifier of the charging station.
 * @param sessionId       The identity assigned to the new charging session.
 * @param requestedEnergy The requested energy.
 * @param requestedAt     The request date and time.
 * @author Juan Diego Flores Rios
 */
public record ChargingSessionCreatedEvent(
        Long stationId,
        Long sessionId,
        Energy requestedEnergy,
        LocalDateTime requestedAt) {

    /**
     * Convenience factory that extracts all needed fields from a saved {@link ChargingSession}.
     *
     * @param chargingSession the saved charging session (must already carry a non-null id)
     * @return a fully populated {@link ChargingSessionCreatedEvent}
     */
    public static ChargingSessionCreatedEvent from(ChargingSession chargingSession) {
        return new ChargingSessionCreatedEvent(
                chargingSession.getStationIdValue(),
                chargingSession.getId(),
                chargingSession.getRequestedEnergy(),
                chargingSession.getRequestedAt());
    }
}
