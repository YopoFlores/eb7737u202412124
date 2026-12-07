package com.electromove.charging.platform.u202412124.charging.application.services;

import com.electromove.charging.platform.u202412124.charging.application.queries.GetChargingSessionByIdQuery;
import com.electromove.charging.platform.u202412124.charging.domain.model.aggregates.ChargingSession;

import java.util.Optional;

/**
 * Application service contract for charging session read queries.
 *
 * @author Juan Diego Flores Rios
 */
public interface ChargingSessionQueryService {
    /**
     * Handles retrieval of a charging session by id.
     *
     * @param query charging session id query
     * @return matching charging session, if found
     * @see GetChargingSessionByIdQuery
     */
    Optional<ChargingSession> handle(GetChargingSessionByIdQuery query);
}
