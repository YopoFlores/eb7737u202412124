package com.electromove.charging.platform.u202412124.charging.domain.model.exceptions;

/**
 * Exception thrown when a charging station is not found.
 * @summary
 * This exception is thrown when the charging station referenced by a charging session does not exist.
 * @see RuntimeException
 * @author Juan Diego Flores Rios
 */
public class ChargingStationNotFoundException extends RuntimeException {
    /**
     * Constructor for the exception.
     * @param chargingStationId The identifier of the charging station that was not found.
     */
    public ChargingStationNotFoundException(Long chargingStationId) {
        super(String.format("Charging station with ID %s not found.", chargingStationId));
    }
}
