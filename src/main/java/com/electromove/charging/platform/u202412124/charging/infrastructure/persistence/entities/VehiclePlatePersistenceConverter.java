package com.electromove.charging.platform.u202412124.charging.infrastructure.persistence.entities;

import com.electromove.charging.platform.u202412124.charging.domain.model.valueobjects.VehiclePlate;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/**
 * Converts vehicle plates between the domain model and persistence column values.
 *
 * @author Juan Diego Flores Rios
 */
@Converter(autoApply = false)
public class VehiclePlatePersistenceConverter implements AttributeConverter<VehiclePlate, String> {

    @Override
    public String convertToDatabaseColumn(VehiclePlate attribute) {
        return attribute == null ? null : attribute.vehiclePlate();
    }

    @Override
    public VehiclePlate convertToEntityAttribute(String dbData) {
        return dbData == null ? null : new VehiclePlate(dbData);
    }
}
