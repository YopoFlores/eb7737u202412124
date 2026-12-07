package com.electromove.charging.platform.u202412124.charging.application.services;

import com.electromove.charging.platform.u202412124.charging.application.commands.CreateChargingSessionCommand;
import com.electromove.charging.platform.u202412124.shared.application.result.ApplicationError;
import com.electromove.charging.platform.u202412124.shared.application.result.Result;

/**
 * Application service contract for commands over charging sessions.
 *
 * @author Juan Diego Flores Rios
 */
public interface ChargingSessionCommandService {
    /**
     * Handles charging session registration with energy reservation.
     *
     * @param command command containing the charging session data
     * @return created charging session id or an application error
     */
    Result<Long, ApplicationError> handle(CreateChargingSessionCommand command);
}
