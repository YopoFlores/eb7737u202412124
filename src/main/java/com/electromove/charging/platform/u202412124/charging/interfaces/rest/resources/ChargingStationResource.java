package com.electromove.charging.platform.u202412124.charging.interfaces.rest.resources;

import com.electromove.charging.platform.u202412124.shared.interfaces.rest.resources.EnergyResource;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Charging station resource. It excludes the audit attributes and the persistence version.
 *
 * @author Juan Diego Flores Rios
 */
@Schema(
    name = "ChargingStationResponse",
    description = "Charging station information response",
    example = "{\"id\": 1, \"stationCode\": \"EM-200001\", \"locationCode\": \"LIM01\", \"availableEnergy\": {\"amount\": 80, \"unit\": \"KWH\"}, \"activeSessionId\": null, \"stationStatus\": \"AVAILABLE\"}"
)
public record ChargingStationResource(
    @Schema(description = "Charging station identifier", example = "1")
    Long id,

    @Schema(description = "Unique station code", example = "EM-200001")
    String stationCode,

    @Schema(description = "Location code", example = "LIM01")
    String locationCode,

    @Schema(description = "Energy available for new reservations")
    EnergyResource availableEnergy,

    @Schema(description = "Identifier of the session that occupies the connector, null when free", example = "1", nullable = true)
    Long activeSessionId,

    @Schema(description = "Calculated station status", example = "AVAILABLE", allowableValues = {"AVAILABLE", "UNAVAILABLE"})
    String stationStatus
) {
}
