package com.electromove.charging.platform.u202412124.charging.application.services;

import com.electromove.charging.platform.u202412124.charging.application.commands.CreateChargingStationCommand;
import com.electromove.charging.platform.u202412124.charging.application.commands.ReserveChargingStationEnergyCommand;
import com.electromove.charging.platform.u202412124.charging.application.commands.SeedChargingStationsCommand;
import com.electromove.charging.platform.u202412124.shared.application.result.ApplicationError;
import com.electromove.charging.platform.u202412124.shared.application.result.Result;

/**
 * Application service contract for commands over charging stations.
 *
 * @author Juan Diego Flores Rios
 */
public interface ChargingStationCommandService {
    /**
     * Handles charging station creation.
     *
     * @param command command containing the charging station data
     * @return created charging station id or an application error
     */
    Result<Long, ApplicationError> handle(CreateChargingStationCommand command);

    /**
     * Handles the seeding of the base charging stations, only when there are no stations.
     *
     * @param command seed command
     */
    void handle(SeedChargingStationsCommand command);

    /**
     * Handles the energy reservation of a charging station for a charging session.
     *
     * <p>It is idempotent: if the session was already processed, the station is not modified.
     * Any failure is raised as an exception so the whole transaction is rolled back.</p>
     *
     * @param command command containing the station id, session id and requested energy
     */
    void handle(ReserveChargingStationEnergyCommand command);
}
