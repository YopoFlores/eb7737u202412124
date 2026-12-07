package com.electromove.charging.platform.u202412124.shared.domain.model.valueobjects;

import java.util.Arrays;
import java.util.Locale;

/**
 * Unit of measure of an amount of energy.
 *
 * @author Juan Diego Flores Rios
 */
public enum EnergyUnit {
    /**
     * Kilowatt-hour.
     */
    KWH,
    /**
     * Watt-hour.
     */
    WH;

    /**
     * Parses an energy unit from its name, ignoring case.
     *
     * @param value the unit name (KWH or WH)
     * @return the energy unit
     * @throws IllegalArgumentException if the value is null or is not a valid unit
     */
    public static EnergyUnit fromName(String value) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException("energy.unit.invalid");
        return Arrays.stream(values())
                .filter(unit -> unit.name().equals(value.trim().toUpperCase(Locale.ROOT)))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("energy.unit.invalid"));
    }
}
