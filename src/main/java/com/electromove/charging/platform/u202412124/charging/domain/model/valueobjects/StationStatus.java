package com.electromove.charging.platform.u202412124.charging.domain.model.valueobjects;

/**
 * Status of a charging station.
 *
 * <p>It is never persisted; it is calculated at runtime by the {@code ChargingStation} aggregate.</p>
 *
 * @author Juan Diego Flores Rios
 */
public enum StationStatus {
    /**
     * The station has available energy and its connector is free.
     */
    AVAILABLE,
    /**
     * The station has no available energy or its connector is occupied.
     */
    UNAVAILABLE
}
