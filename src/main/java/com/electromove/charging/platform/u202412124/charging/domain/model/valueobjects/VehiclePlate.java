package com.electromove.charging.platform.u202412124.charging.domain.model.valueobjects;

import org.jspecify.annotations.NullMarked;

/**
 * Value object representing the plate of the vehicle of a charging session.
 *
 * @param vehiclePlate The plate: three uppercase letters followed by three digits, without spaces or hyphens (e.g. ABC123).
 * @author Juan Diego Flores Rios
 */
@NullMarked
public record VehiclePlate(String vehiclePlate) {

    private static final String VEHICLE_PLATE_PATTERN = "^[A-Z]{3}\\d{3}$";

    /**
     * Compact constructor for {@link VehiclePlate}.
     *
     * @throws IllegalArgumentException if vehiclePlate is null or does not match the format ABC123.
     */
    public VehiclePlate {
        if (vehiclePlate == null || !vehiclePlate.matches(VEHICLE_PLATE_PATTERN)) {
            throw new IllegalArgumentException("charging-session.vehicle-plate.invalid");
        }
    }
}
