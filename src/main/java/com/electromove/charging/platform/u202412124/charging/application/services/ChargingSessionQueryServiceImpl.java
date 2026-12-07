package com.electromove.charging.platform.u202412124.charging.application.services;

import com.electromove.charging.platform.u202412124.charging.application.queries.GetChargingSessionByIdQuery;
import com.electromove.charging.platform.u202412124.charging.application.services.ChargingSessionQueryService;
import com.electromove.charging.platform.u202412124.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u202412124.charging.domain.repositories.ChargingSessionRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Application service that resolves charging session read queries.
 *
 * @author Juan Diego Flores Rios
 */
@Service
public class ChargingSessionQueryServiceImpl implements ChargingSessionQueryService {
    private final ChargingSessionRepository chargingSessionRepository;

    public ChargingSessionQueryServiceImpl(ChargingSessionRepository chargingSessionRepository) {
        this.chargingSessionRepository = chargingSessionRepository;
    }

    @Override
    public Optional<ChargingSession> handle(GetChargingSessionByIdQuery query) {
        return chargingSessionRepository.findById(query.chargingSessionId());
    }
}
