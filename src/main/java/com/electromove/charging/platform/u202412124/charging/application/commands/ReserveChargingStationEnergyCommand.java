package com.electromove.charging.platform.u202412124.charging.application.commands;

import com.electromove.charging.platform.u202412124.shared.domain.model.valueobjects.Energy;

/**
 * Command to reserve energy of a charging station for a charging session.
 *
 * @param stationId       The charging station identifier. Cannot be null or less than 1.
 * @param sessionId       The charging session identifier. Cannot be null or less than 1.
 * @param requestedEnergy The requested energy. Cannot be null.
 * @author Juan Diego Flores Rios
 */
public record ReserveChargingStationEnergyCommand(Long stationId, Long sessionId, Energy requestedEnergy) {
    /**
     * Compact constructor for ReserveChargingStationEnergyCommand.
     *
     * @throws IllegalArgumentException if a value is null or less than 1.
     */
    public ReserveChargingStationEnergyCommand {
        if (stationId == null || stationId < 1)
            throw new IllegalArgumentException("charging-session.station-id.invalid");
        if (sessionId == null || sessionId < 1)
            throw new IllegalArgumentException("charging-session.id.required");
        if (requestedEnergy == null) throw new IllegalArgumentException("energy.required");
    }
}
