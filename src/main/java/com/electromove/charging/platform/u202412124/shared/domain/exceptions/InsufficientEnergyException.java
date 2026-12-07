package com.electromove.charging.platform.u202412124.shared.domain.exceptions;

/**
 * Exception thrown when an energy subtraction would produce a negative amount.
 * @summary
 * This exception is thrown when the requested energy exceeds the available energy.
 * @see RuntimeException
 * @author Juan Diego Flores Rios
 */
public class InsufficientEnergyException extends RuntimeException {
    /**
     * Constructor for the exception.
     */
    public InsufficientEnergyException() {
        super("energy.insufficient");
    }
}
