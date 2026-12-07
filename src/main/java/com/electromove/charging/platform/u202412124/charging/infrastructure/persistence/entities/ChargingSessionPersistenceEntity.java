package com.electromove.charging.platform.u202412124.charging.infrastructure.persistence.entities;

import com.electromove.charging.platform.u202412124.charging.domain.model.valueobjects.ChargingStationId;
import com.electromove.charging.platform.u202412124.charging.domain.model.valueobjects.SessionStatus;
import com.electromove.charging.platform.u202412124.charging.domain.model.valueobjects.VehiclePlate;
import com.electromove.charging.platform.u202412124.charging.infrastructure.persistence.entities.ChargingStationIdPersistenceConverter;
import com.electromove.charging.platform.u202412124.charging.infrastructure.persistence.entities.VehiclePlatePersistenceConverter;
import com.electromove.charging.platform.u202412124.shared.infrastructure.persistence.jpa.embeddables.EnergyEmbeddable;
import com.electromove.charging.platform.u202412124.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * JPA persistence entity for charging sessions.
 *
 * @author Juan Diego Flores Rios
 */
@Entity
@Table(name = "charging_sessions")
@Getter
@Setter
@NoArgsConstructor
public class ChargingSessionPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Convert(converter = ChargingStationIdPersistenceConverter.class)
    @Column(name = "station_id", nullable = false)
    private ChargingStationId stationId;

    @Convert(converter = VehiclePlatePersistenceConverter.class)
    @Column(name = "vehicle_plate", nullable = false, length = 6)
    private VehiclePlate vehiclePlate;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "amount", column = @Column(name = "requested_energy_amount", nullable = false, precision = 15, scale = 2)),
            @AttributeOverride(name = "unit", column = @Column(name = "requested_energy_unit", nullable = false, length = 3))
    })
    private EnergyEmbeddable requestedEnergy;

    @Enumerated(EnumType.STRING)
    @Column(name = "session_status", nullable = false, length = 10)
    private SessionStatus sessionStatus;

    @Column(name = "requested_at", nullable = false)
    private LocalDateTime requestedAt;
}
