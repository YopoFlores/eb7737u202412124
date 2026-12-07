package com.electromove.charging.platform.u202412124.charging.interfaces.rest.assemblers;

import com.electromove.charging.platform.u202412124.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u202412124.charging.interfaces.rest.resources.ChargingSessionResource;
import com.electromove.charging.platform.u202412124.shared.interfaces.rest.transform.EnergyAssembler;

/**
 * Assembler that converts {@link ChargingSession} aggregates into REST {@link ChargingSessionResource} objects.
 *
 * @author Juan Diego Flores Rios
 */
public class ChargingSessionResourceFromEntityAssembler {
    /**
     * Converts a charging session aggregate to its REST representation.
     *
     * @param entity charging session aggregate
     * @return charging session resource
     */
    public static ChargingSessionResource toResourceFromEntity(ChargingSession entity) {
        return new ChargingSessionResource(
                entity.getId(),
                entity.getStationIdValue(),
                entity.getVehiclePlateValue(),
                EnergyAssembler.toResourceFromValueObject(entity.getRequestedEnergy()),
                entity.getRequestedAt().format(CreateChargingSessionCommandFromResourceAssembler.REQUESTED_AT_FORMATTER),
                entity.getSessionStatus().name());
    }
}
