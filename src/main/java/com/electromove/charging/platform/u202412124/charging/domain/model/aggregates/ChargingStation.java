package com.electromove.charging.platform.u202412124.charging.domain.model.aggregates;

import com.electromove.charging.platform.u202412124.charging.domain.model.exceptions.ChargingStationUnavailableException;
import com.electromove.charging.platform.u202412124.charging.domain.model.valueobjects.StationCode;
import com.electromove.charging.platform.u202412124.charging.domain.model.valueobjects.StationStatus;
import com.electromove.charging.platform.u202412124.shared.domain.exceptions.EnergyUnitMismatchException;
import com.electromove.charging.platform.u202412124.shared.domain.exceptions.InsufficientEnergyException;
import com.electromove.charging.platform.u202412124.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.electromove.charging.platform.u202412124.shared.domain.model.valueobjects.Energy;
import lombok.Getter;

import java.util.Objects;

/**
 * ChargingStation aggregate root.
 *
 * <p>
 * Represents a charging station with a single connector and a storage battery.
 * The available energy is the energy that can still be reserved, and the active session id
 * marks the connector as occupied. The station status is calculated at runtime.
 * </p>
 *
 * @author Juan Diego Flores Rios
 */
@Getter
public class ChargingStation extends AbstractDomainAggregateRoot<ChargingStation> {
    /**
     * The unique identifier for the charging station.
     */
    private Long id;

    /**
     * The unique business code of the charging station.
     */
    private StationCode stationCode;

    /**
     * The location code of the charging station.
     */
    private String locationCode;

    /**
     * The energy available for new reservations.
     */
    private Energy availableEnergy;

    /**
     * The identifier of the session that occupies the connector, or null when the connector is free.
     */
    private Long activeSessionId;

    /**
     * The persistence version read when the aggregate was loaded, used for optimistic locking.
     */
    private Long version;

    /**
     * Default constructor used for reconstitution.
     */
    private ChargingStation() {
    }

    /**
     * Constructor for ChargingStation.
     *
     * @param stationCode     The station code with format EM-XXXXXX.
     * @param locationCode    The location code. Cannot be null or blank.
     * @param availableEnergy The available energy. Cannot be null.
     * @throws IllegalArgumentException if a value is invalid.
     */
    public ChargingStation(String stationCode, String locationCode, Energy availableEnergy) {
        if (locationCode == null || locationCode.isBlank())
            throw new IllegalArgumentException("charging-station.location-code.required");
        if (availableEnergy == null) throw new IllegalArgumentException("energy.required");
        this.stationCode = new StationCode(stationCode);
        this.locationCode = locationCode;
        this.availableEnergy = availableEnergy;
        this.activeSessionId = null;
    }

    /**
     * Reconstitutes an existing charging station from persistence state.
     *
     * @param id              The unique identifier.
     * @param stationCode     The station code.
     * @param locationCode    The location code.
     * @param availableEnergy The available energy.
     * @param activeSessionId The active session identifier, it can be null.
     * @param version         The persistence version read from the database.
     * @return The reconstituted ChargingStation instance.
     */
    public static ChargingStation reconstitute(
            Long id,
            StationCode stationCode,
            String locationCode,
            Energy availableEnergy,
            Long activeSessionId,
            Long version) {
        var chargingStation = new ChargingStation();
        chargingStation.id = id;
        chargingStation.stationCode = stationCode;
        chargingStation.locationCode = locationCode;
        chargingStation.availableEnergy = availableEnergy;
        chargingStation.activeSessionId = activeSessionId;
        chargingStation.version = version;
        return chargingStation;
    }

    /**
     * Calculates the station status.
     *
     * @return AVAILABLE when the available energy is greater than zero and the connector is free;
     * otherwise UNAVAILABLE
     */
    public StationStatus getStationStatus() {
        return this.availableEnergy.isPositive() && this.activeSessionId == null
                ? StationStatus.AVAILABLE
                : StationStatus.UNAVAILABLE;
    }

    /**
     * Checks whether the station can receive a new charging session.
     *
     * @return {@code true} only when the station status is AVAILABLE
     */
    public boolean isEligibleForCharging() {
        return getStationStatus() == StationStatus.AVAILABLE;
    }

    /**
     * Checks whether a session is the one that currently occupies the connector.
     *
     * @param sessionId The session identifier.
     * @return {@code true} when the session was already processed by this station
     */
    public boolean hasActiveSession(Long sessionId) {
        return this.activeSessionId != null && Objects.equals(this.activeSessionId, sessionId);
    }

    /**
     * Validates that the requested energy can be reserved, in the required order:
     * eligibility, unit and available amount.
     *
     * @param requestedEnergy The requested energy.
     * @throws ChargingStationUnavailableException if the station is not eligible for charging
     * @throws EnergyUnitMismatchException         if the units are different
     * @throws InsufficientEnergyException         if the requested amount exceeds the available amount
     */
    public void validateReservation(Energy requestedEnergy) {
        if (!isEligibleForCharging()) throw new ChargingStationUnavailableException();
        if (!this.availableEnergy.hasSameUnitAs(requestedEnergy)) throw new EnergyUnitMismatchException();
        if (!this.availableEnergy.covers(requestedEnergy)) throw new InsufficientEnergyException();
    }

    /**
     * Reserves energy for a charging session: revalidates the reservation, subtracts the energy
     * and assigns the session to the connector.
     *
     * @param sessionId       The charging session identifier.
     * @param requestedEnergy The requested energy.
     * @throws IllegalArgumentException            if sessionId is null
     * @throws ChargingStationUnavailableException if the station is not eligible for charging
     * @throws EnergyUnitMismatchException         if the units are different
     * @throws InsufficientEnergyException         if the requested amount exceeds the available amount
     */
    public void reserveEnergy(Long sessionId, Energy requestedEnergy) {
        if (sessionId == null) throw new IllegalArgumentException("charging-session.id.required");
        validateReservation(requestedEnergy);
        this.availableEnergy = this.availableEnergy.subtract(requestedEnergy);
        this.activeSessionId = sessionId;
    }

    /**
     * Gets the station code value.
     *
     * @return The station code as a String.
     */
    public String getStationCodeValue() {
        return this.stationCode.stationCode();
    }
}
