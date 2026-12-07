package com.electromove.charging.platform.u202412124.charging.domain.model.aggregates;

import com.electromove.charging.platform.u202412124.charging.domain.model.events.ChargingSessionCreatedEvent;
import com.electromove.charging.platform.u202412124.charging.domain.model.valueobjects.ChargingStationId;
import com.electromove.charging.platform.u202412124.charging.domain.model.valueobjects.SessionStatus;
import com.electromove.charging.platform.u202412124.charging.domain.model.valueobjects.VehiclePlate;
import com.electromove.charging.platform.u202412124.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.electromove.charging.platform.u202412124.shared.domain.model.valueobjects.Energy;
import lombok.Getter;

import java.time.LocalDateTime;
import java.time.ZoneId;

/**
 * ChargingSession aggregate root.
 *
 * <p>
 * Represents a charging session request that reserves energy and occupies the connector
 * of a charging station. A valid session always starts in PENDING status.
 * </p>
 *
 * @author Juan Diego Flores Rios
 */
@Getter
public class ChargingSession extends AbstractDomainAggregateRoot<ChargingSession> {

    /**
     * Time zone used to validate the request date and time.
     */
    public static final ZoneId LIMA_ZONE_ID = ZoneId.of("America/Lima");

    /**
     * The unique identifier for the charging session.
     */
    private Long id;

    /**
     * The identifier of the charging station of the session.
     */
    private ChargingStationId stationId;

    /**
     * The plate of the vehicle.
     */
    private VehiclePlate vehiclePlate;

    /**
     * The requested energy, strictly greater than zero.
     */
    private Energy requestedEnergy;

    /**
     * The session status.
     */
    private SessionStatus sessionStatus;

    /**
     * The request date and time.
     */
    private LocalDateTime requestedAt;

    /**
     * Default constructor used for reconstitution.
     */
    private ChargingSession() {
    }

    /**
     * Constructor for ChargingSession. The session starts in PENDING status.
     *
     * @param stationId       The charging station identifier.
     * @param vehiclePlate    The vehicle plate with format ABC123.
     * @param requestedEnergy The requested energy. Must be strictly greater than zero.
     * @param requestedAt     The request date and time. Cannot be later than now in America/Lima.
     * @throws IllegalArgumentException if a value is missing or invalid.
     */
    public ChargingSession(Long stationId, String vehiclePlate, Energy requestedEnergy, LocalDateTime requestedAt) {
        if (requestedEnergy == null) throw new IllegalArgumentException("energy.required");
        if (!requestedEnergy.isPositive())
            throw new IllegalArgumentException("charging-session.requested-energy.not-positive");
        if (requestedAt == null) throw new IllegalArgumentException("charging-session.requested-at.required");
        if (requestedAt.isAfter(LocalDateTime.now(LIMA_ZONE_ID)))
            throw new IllegalArgumentException("charging-session.requested-at.future");
        this.stationId = new ChargingStationId(stationId);
        this.vehiclePlate = new VehiclePlate(vehiclePlate);
        this.requestedEnergy = requestedEnergy;
        this.requestedAt = requestedAt;
        this.sessionStatus = SessionStatus.PENDING;
    }

    /**
     * Reconstitutes an existing charging session from persistence state.
     *
     * @param id              The unique identifier.
     * @param stationId       The charging station identifier.
     * @param vehiclePlate    The vehicle plate.
     * @param requestedEnergy The requested energy.
     * @param sessionStatus   The session status.
     * @param requestedAt     The request date and time.
     * @return The reconstituted ChargingSession instance.
     */
    public static ChargingSession reconstitute(
            Long id,
            ChargingStationId stationId,
            VehiclePlate vehiclePlate,
            Energy requestedEnergy,
            SessionStatus sessionStatus,
            LocalDateTime requestedAt) {
        var chargingSession = new ChargingSession();
        chargingSession.id = id;
        chargingSession.stationId = stationId;
        chargingSession.vehiclePlate = vehiclePlate;
        chargingSession.requestedEnergy = requestedEnergy;
        chargingSession.sessionStatus = sessionStatus;
        chargingSession.requestedAt = requestedAt;
        return chargingSession;
    }

    /**
     * Registers a {@link ChargingSessionCreatedEvent} so the infrastructure can publish it
     * once the charging session has been persisted and carries its identifier.
     */
    public void onCreated() {
        registerDomainEvent(ChargingSessionCreatedEvent.from(this));
    }

    /**
     * Gets the charging station identifier value.
     *
     * @return The charging station identifier as a Long.
     */
    public Long getStationIdValue() {
        return this.stationId.chargingStationId();
    }

    /**
     * Gets the vehicle plate value.
     *
     * @return The vehicle plate as a String.
     */
    public String getVehiclePlateValue() {
        return this.vehiclePlate.vehiclePlate();
    }
}
