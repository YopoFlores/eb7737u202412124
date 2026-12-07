package com.electromove.charging.platform.u202412124.charging.infrastructure.persistence.entities;

import com.electromove.charging.platform.u202412124.charging.domain.model.valueobjects.StationCode;
import com.electromove.charging.platform.u202412124.charging.infrastructure.persistence.entities.StationCodePersistenceConverter;
import com.electromove.charging.platform.u202412124.shared.infrastructure.persistence.jpa.embeddables.EnergyEmbeddable;
import com.electromove.charging.platform.u202412124.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * JPA persistence entity for charging stations.
 *
 * <p>The station status is intentionally not persisted. The {@code version} attribute
 * enables optimistic locking.</p>
 *
 * @author Juan Diego Flores Rios
 */
@Entity
@Table(name = "charging_stations")
@Getter
@Setter
@NoArgsConstructor
public class ChargingStationPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Convert(converter = StationCodePersistenceConverter.class)
    @Column(name = "station_code", nullable = false, unique = true, length = 9)
    private StationCode stationCode;

    @Column(name = "location_code", nullable = false)
    private String locationCode;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "amount", column = @Column(name = "available_energy_amount", nullable = false, precision = 15, scale = 2)),
            @AttributeOverride(name = "unit", column = @Column(name = "available_energy_unit", nullable = false, length = 3))
    })
    private EnergyEmbeddable availableEnergy;

    @Column(name = "active_session_id")
    private Long activeSessionId;

    @Version
    @Column(name = "version")
    private Long version;
}
