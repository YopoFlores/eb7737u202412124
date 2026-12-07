package com.electromove.charging.platform.u202412124.charging.application.services;

import com.electromove.charging.platform.u202412124.charging.application.queries.GetAllChargingStationsQuery;
import com.electromove.charging.platform.u202412124.charging.domain.model.aggregates.ChargingStation;

import java.util.List;

/**
 * Application service contract for charging station read queries.
 *
 * @author Juan Diego Flores Rios
 */
public interface ChargingStationQueryService {
    /**
     * Handles retrieval of all charging stations.
     *
     * @param query all charging stations query
     * @return list of charging stations
     * @see GetAllChargingStationsQuery
     */
    List<ChargingStation> handle(GetAllChargingStationsQuery query);
}
