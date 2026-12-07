package com.electromove.charging.platform.u202412124.charging.application.commands;

import com.electromove.charging.platform.u202412124.shared.domain.model.valueobjects.Energy;

/**
 * Command to create a charging station.
 *
 * @param stationCode     The station code. Cannot be null or blank.
 * @param locationCode    The location code. Cannot be null or blank.
 * @param availableEnergy The available energy. Cannot be null.
 * @author Juan Diego Flores Rios
 */
public record CreateChargingStationCommand(String stationCode, String locationCode, Energy availableEnergy) {
    /**
     * Compact constructor for CreateChargingStationCommand.
     *
     * @throws IllegalArgumentException if a value is null or blank.
     */
    public CreateChargingStationCommand {
        if (stationCode == null || stationCode.isBlank())
            throw new IllegalArgumentException("charging-station.station-code.invalid");
        if (locationCode == null || locationCode.isBlank())
            throw new IllegalArgumentException("charging-station.location-code.required");
        if (availableEnergy == null) throw new IllegalArgumentException("energy.required");
    }
}
