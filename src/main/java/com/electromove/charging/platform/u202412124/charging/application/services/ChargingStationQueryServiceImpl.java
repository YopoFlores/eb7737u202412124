package com.electromove.charging.platform.u202412124.charging.application.services;

import com.electromove.charging.platform.u202412124.charging.application.queries.GetAllChargingStationsQuery;
import com.electromove.charging.platform.u202412124.charging.application.services.ChargingStationQueryService;
import com.electromove.charging.platform.u202412124.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u202412124.charging.domain.repositories.ChargingStationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Application service that resolves charging station read queries.
 *
 * @author Juan Diego Flores Rios
 */
@Service
public class ChargingStationQueryServiceImpl implements ChargingStationQueryService {
    private final ChargingStationRepository chargingStationRepository;

    public ChargingStationQueryServiceImpl(ChargingStationRepository chargingStationRepository) {
        this.chargingStationRepository = chargingStationRepository;
    }

    @Override
    public List<ChargingStation> handle(GetAllChargingStationsQuery query) {
        return chargingStationRepository.findAll();
    }
}
