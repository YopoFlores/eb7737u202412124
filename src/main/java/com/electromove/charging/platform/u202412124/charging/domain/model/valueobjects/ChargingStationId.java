package com.electromove.charging.platform.u202412124.charging.domain.model.valueobjects;

import org.jspecify.annotations.NullMarked;

/**
 * Value object representing a charging station identifier.
 *
 * <p>
 * It allows the {@code ChargingSession} aggregate to reference a {@code ChargingStation}
 * strictly by identity.
 * </p>
 *
 * @param chargingStationId The charging station identifier. Cannot be null or less than 1.
 * @author Juan Diego Flores Rios
 */
@NullMarked
public record ChargingStationId(Long chargingStationId) {

    /**
     * Compact constructor for {@link ChargingStationId}.
     *
     * @throws IllegalArgumentException if {@code chargingStationId} is null or less than 1.
     */
    public ChargingStationId {
        if (chargingStationId == null || chargingStationId < 1) {
            throw new IllegalArgumentException("charging-session.station-id.invalid");
        }
    }
}
