package com.electromove.charging.platform.u202412124.charging.domain.repositories;

import com.electromove.charging.platform.u202412124.charging.domain.model.aggregates.ChargingSession;

import java.util.Optional;

/**
 * Charging session repository port.
 *
 * @author Juan Diego Flores Rios
 */
public interface ChargingSessionRepository {
    Optional<ChargingSession> findById(Long id);

    ChargingSession save(ChargingSession chargingSession);
}
