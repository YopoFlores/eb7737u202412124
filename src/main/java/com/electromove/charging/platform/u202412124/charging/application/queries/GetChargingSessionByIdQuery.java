package com.electromove.charging.platform.u202412124.charging.application.queries;

/**
 * Query to get a charging session by id.
 *
 * @param chargingSessionId The charging session identifier. Cannot be null or less than 1.
 * @author Juan Diego Flores Rios
 */
public record GetChargingSessionByIdQuery(Long chargingSessionId) {
    /**
     * Compact constructor for GetChargingSessionByIdQuery.
     *
     * @throws IllegalArgumentException if chargingSessionId is null or less than 1.
     */
    public GetChargingSessionByIdQuery {
        if (chargingSessionId == null || chargingSessionId < 1)
            throw new IllegalArgumentException("charging-session.id.required");
    }
}
