package com.electromove.charging.platform.u202412124.charging.domain.model.valueobjects;

import org.jspecify.annotations.NullMarked;

/**
 * Value object representing the unique business code of a charging station.
 *
 * @param stationCode The station code with format {@code EM-XXXXXX}, where X are six digits.
 * @author Juan Diego Flores Rios
 */
@NullMarked
public record StationCode(String stationCode) {

    private static final String STATION_CODE_PATTERN = "^EM-\\d{6}$";

    /**
     * Compact constructor for {@link StationCode}.
     *
     * @throws IllegalArgumentException if stationCode is null or does not match the format EM-XXXXXX.
     */
    public StationCode {
        if (stationCode == null || !stationCode.matches(STATION_CODE_PATTERN)) {
            throw new IllegalArgumentException("charging-station.station-code.invalid");
        }
    }
}
