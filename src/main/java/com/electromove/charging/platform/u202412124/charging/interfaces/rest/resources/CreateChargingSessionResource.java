package com.electromove.charging.platform.u202412124.charging.interfaces.rest.resources;

import com.electromove.charging.platform.u202412124.shared.interfaces.rest.resources.EnergyResource;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Create charging session resource.
 *
 * @author Juan Diego Flores Rios
 */
@Schema(
    name = "CreateChargingSessionRequest",
    description = "Request payload for registering a new charging session",
    example = "{\"stationId\": 1, \"vehiclePlate\": \"ABC123\", \"requestedEnergy\": {\"amount\": 25.0, \"unit\": \"KWH\"}, \"requestedAt\": \"2026-12-01 07:00:00\"}"
)
public record CreateChargingSessionResource(
    @Schema(description = "Charging station identifier", example = "1")
    Long stationId,

    @Schema(description = "Vehicle plate: three uppercase letters and three digits", example = "ABC123")
    String vehiclePlate,

    @Schema(description = "Requested energy, strictly greater than zero")
    EnergyResource requestedEnergy,

    @Schema(description = "Request date and time with pattern yyyy-MM-dd HH:mm:ss, not later than now (America/Lima)",
            example = "2026-12-01 07:00:00")
    String requestedAt
) {
}
