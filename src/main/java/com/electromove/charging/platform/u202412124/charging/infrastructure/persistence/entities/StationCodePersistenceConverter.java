package com.electromove.charging.platform.u202412124.charging.infrastructure.persistence.entities;

import com.electromove.charging.platform.u202412124.charging.domain.model.valueobjects.StationCode;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/**
 * Converts station codes between the domain model and persistence column values.
 *
 * @author Juan Diego Flores Rios
 */
@Converter(autoApply = false)
public class StationCodePersistenceConverter implements AttributeConverter<StationCode, String> {

    @Override
    public String convertToDatabaseColumn(StationCode attribute) {
        return attribute == null ? null : attribute.stationCode();
    }

    @Override
    public StationCode convertToEntityAttribute(String dbData) {
        return dbData == null ? null : new StationCode(dbData);
    }
}
