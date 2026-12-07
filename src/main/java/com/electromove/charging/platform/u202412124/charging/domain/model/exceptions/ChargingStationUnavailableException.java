package com.electromove.charging.platform.u202412124.charging.domain.model.exceptions;

/**
 * Exception thrown when a charging station is not eligible for charging.
 * @summary
 * This exception is thrown when the station has no available energy or its connector is already occupied.
 * @see RuntimeException
 * @author Juan Diego Flores Rios
 */
public class ChargingStationUnavailableException extends RuntimeException {
    /**
     * Constructor for the exception.
     */
    public ChargingStationUnavailableException() {
        super("charging-station.unavailable");
    }
}
