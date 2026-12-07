package com.electromove.charging.platform.u202412124.charging.interfaces.rest.assemblers;

import com.electromove.charging.platform.u202412124.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u202412124.charging.interfaces.rest.resources.ChargingStationResource;
import com.electromove.charging.platform.u202412124.shared.interfaces.rest.transform.EnergyAssembler;

/**
 * Assembler that converts {@link ChargingStation} aggregates into REST {@link ChargingStationResource} objects.
 *
 * @author Juan Diego Flores Rios
 */
public class ChargingStationResourceFromEntityAssembler {
    /**
     * Converts a charging station aggregate to its REST representation.
     *
     * @param entity charging station aggregate
     * @return charging station resource
     */
    public static ChargingStationResource toResourceFromEntity(ChargingStation entity) {
        return new ChargingStationResource(
                entity.getId(),
                entity.getStationCodeValue(),
                entity.getLocationCode(),
                EnergyAssembler.toResourceFromValueObject(entity.getAvailableEnergy()),
                entity.getActiveSessionId(),
                entity.getStationStatus().name());
    }
}
