package com.electromove.charging.platform.u202412124.charging.domain.repositories;

import com.electromove.charging.platform.u202412124.charging.domain.model.aggregates.ChargingStation;

import java.util.List;
import java.util.Optional;

/**
 * Charging station repository port.
 *
 * @author Juan Diego Flores Rios
 */
public interface ChargingStationRepository {
    Optional<ChargingStation> findById(Long id);

    List<ChargingStation> findAll();

    ChargingStation save(ChargingStation chargingStation);

    long count();
}
