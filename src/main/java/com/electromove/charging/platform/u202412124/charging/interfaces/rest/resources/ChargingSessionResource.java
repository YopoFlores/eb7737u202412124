package com.electromove.charging.platform.u202412124.charging.interfaces.rest.resources;

import com.electromove.charging.platform.u202412124.shared.interfaces.rest.resources.EnergyResource;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Charging session resource. It excludes the audit attributes.
 *
 * @author Juan Diego Flores Rios
 */
@Schema(
    name = "ChargingSessionResponse",
    description = "Charging session information response",
    example = "{\"id\": 1, \"stationId\": 1, \"vehiclePlate\": \"ABC123\", \"requestedEnergy\": {\"amount\": 25.0, \"unit\": \"KWH\"}, \"requestedAt\": \"2026-12-01 07:00:00\", \"sessionStatus\": \"PENDING\"}"
)
public record ChargingSessionResource(
    @Schema(description = "Charging session identifier", example = "1")
    Long id,

    @Schema(description = "Charging station identifier", example = "1")
    Long stationId,

    @Schema(description = "Vehicle plate", example = "ABC123")
    String vehiclePlate,

    @Schema(description = "Requested energy")
    EnergyResource requestedEnergy,

    @Schema(description = "Request date and time", example = "2026-12-01 07:00:00")
    String requestedAt,

    @Schema(description = "Session status", example = "PENDING")
    String sessionStatus
) {
}
