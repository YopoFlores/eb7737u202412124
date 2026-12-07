package com.electromove.charging.platform.u202412124.shared.domain.exceptions;

/**
 * Exception thrown when two energy amounts are combined with different units.
 * @summary
 * Energy amounts are never converted between units, so different units cannot be combined.
 * @see RuntimeException
 * @author Juan Diego Flores Rios
 */
public class EnergyUnitMismatchException extends RuntimeException {
    /**
     * Constructor for the exception.
     */
    public EnergyUnitMismatchException() {
        super("energy.unit.mismatch");
    }
}
