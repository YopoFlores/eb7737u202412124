package com.electromove.charging.platform.u202412124.charging.infrastructure.persistence.entities;

import com.electromove.charging.platform.u202412124.charging.domain.model.valueobjects.ChargingStationId;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/**
 * Converts charging station IDs between the domain model and persistence column values.
 *
 * @author Juan Diego Flores Rios
 */
@Converter(autoApply = false)
public class ChargingStationIdPersistenceConverter implements AttributeConverter<ChargingStationId, Long> {

    @Override
    public Long convertToDatabaseColumn(ChargingStationId attribute) {
        return attribute == null ? null : attribute.chargingStationId();
    }

    @Override
    public ChargingStationId convertToEntityAttribute(Long dbData) {
        return dbData == null ? null : new ChargingStationId(dbData);
    }
}
