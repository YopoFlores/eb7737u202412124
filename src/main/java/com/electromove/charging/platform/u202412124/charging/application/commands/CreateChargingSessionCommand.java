package com.electromove.charging.platform.u202412124.charging.application.commands;

import com.electromove.charging.platform.u202412124.shared.domain.model.valueobjects.Energy;

import java.time.LocalDateTime;

/**
 * Command to register a charging session.
 *
 * @param stationId       The charging station identifier. Cannot be null or less than 1.
 * @param vehiclePlate    The vehicle plate. Cannot be null or blank.
 * @param requestedEnergy The requested energy. Cannot be null.
 * @param requestedAt     The request date and time. Cannot be null.
 * @author Juan Diego Flores Rios
 */
public record CreateChargingSessionCommand(Long stationId, String vehiclePlate, Energy requestedEnergy,
                                           LocalDateTime requestedAt) {
    /**
     * Compact constructor for CreateChargingSessionCommand.
     *
     * @throws IllegalArgumentException if a value is null, blank or less than 1.
     */
    public CreateChargingSessionCommand {
        if (stationId == null || stationId < 1)
            throw new IllegalArgumentException("charging-session.station-id.invalid");
        if (vehiclePlate == null || vehiclePlate.isBlank())
            throw new IllegalArgumentException("charging-session.vehicle-plate.invalid");
        if (requestedEnergy == null) throw new IllegalArgumentException("energy.required");
        if (requestedAt == null) throw new IllegalArgumentException("charging-session.requested-at.required");
    }
}
