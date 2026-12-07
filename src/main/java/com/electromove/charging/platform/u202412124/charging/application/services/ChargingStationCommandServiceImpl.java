package com.electromove.charging.platform.u202412124.charging.application.services;

import com.electromove.charging.platform.u202412124.charging.application.commands.CreateChargingStationCommand;
import com.electromove.charging.platform.u202412124.charging.application.commands.ReserveChargingStationEnergyCommand;
import com.electromove.charging.platform.u202412124.charging.application.commands.SeedChargingStationsCommand;
import com.electromove.charging.platform.u202412124.charging.application.services.ChargingStationCommandService;
import com.electromove.charging.platform.u202412124.charging.domain.model.exceptions.ChargingStationNotFoundException;
import com.electromove.charging.platform.u202412124.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u202412124.charging.domain.repositories.ChargingStationRepository;
import com.electromove.charging.platform.u202412124.shared.application.result.ApplicationError;
import com.electromove.charging.platform.u202412124.shared.application.result.Result;
import com.electromove.charging.platform.u202412124.shared.domain.model.valueobjects.Energy;
import com.electromove.charging.platform.u202412124.shared.domain.model.valueobjects.EnergyUnit;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

/**
 * Application service that executes charging station commands.
 *
 * @author Juan Diego Flores Rios
 */
@Service
public class ChargingStationCommandServiceImpl implements ChargingStationCommandService {
    private final ChargingStationRepository chargingStationRepository;

    public ChargingStationCommandServiceImpl(ChargingStationRepository chargingStationRepository) {
        this.chargingStationRepository = chargingStationRepository;
    }

    @Override
    public Result<Long, ApplicationError> handle(CreateChargingStationCommand command) {
        try {
            var chargingStation = new ChargingStation(command.stationCode(), command.locationCode(), command.availableEnergy());
            chargingStation = chargingStationRepository.save(chargingStation);
            return Result.success(chargingStation.getId());
        } catch (Exception e) {
            return Result.failure(ApplicationError.unexpected("create-charging-station", e.getMessage()));
        }
    }

    /**
     * Seeds the base charging stations only when the table is empty.
     *
     * @param command seed command
     */
    @Override
    public void handle(SeedChargingStationsCommand command) {
        if (chargingStationRepository.count() > 0) return;
        List.of(
                new CreateChargingStationCommand("EM-200001", "LIM01", new Energy(new BigDecimal("80"), EnergyUnit.KWH)),
                new CreateChargingStationCommand("EM-200002", "LIM02", new Energy(new BigDecimal("120000"), EnergyUnit.WH)),
                new CreateChargingStationCommand("EM-200003", "LIM03", new Energy(new BigDecimal("0"), EnergyUnit.KWH)),
                new CreateChargingStationCommand("EM-200004", "LIM04", new Energy(new BigDecimal("65.5"), EnergyUnit.KWH))
        ).forEach(this::handle);
    }

    /**
     * Reserves energy for a charging session.
     *
     * <p>First checks whether the session was already processed (idempotency); in that case it finishes
     * without changes. Otherwise the aggregate revalidates eligibility, unit and available energy,
     * subtracts the energy and assigns the active session. The station is saved with the version read
     * originally, so a concurrent modification raises an optimistic locking failure.</p>
     *
     * @param command command containing the station id, session id and requested energy
     */
    @Override
    public void handle(ReserveChargingStationEnergyCommand command) {
        var chargingStation = chargingStationRepository.findById(command.stationId())
                .orElseThrow(() -> new ChargingStationNotFoundException(command.stationId()));
        if (chargingStation.hasActiveSession(command.sessionId())) return;
        chargingStation.reserveEnergy(command.sessionId(), command.requestedEnergy());
        chargingStationRepository.save(chargingStation);
    }
}
