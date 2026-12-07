package com.electromove.charging.platform.u202412124.charging.application.services;

import com.electromove.charging.platform.u202412124.charging.application.commands.CreateChargingSessionCommand;
import com.electromove.charging.platform.u202412124.charging.application.services.ChargingSessionCommandService;
import com.electromove.charging.platform.u202412124.charging.domain.model.exceptions.ChargingStationNotFoundException;
import com.electromove.charging.platform.u202412124.charging.domain.model.exceptions.ChargingStationUnavailableException;
import com.electromove.charging.platform.u202412124.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u202412124.charging.domain.repositories.ChargingSessionRepository;
import com.electromove.charging.platform.u202412124.charging.domain.repositories.ChargingStationRepository;
import com.electromove.charging.platform.u202412124.shared.application.result.ApplicationError;
import com.electromove.charging.platform.u202412124.shared.application.result.Result;
import com.electromove.charging.platform.u202412124.shared.domain.exceptions.EnergyUnitMismatchException;
import com.electromove.charging.platform.u202412124.shared.domain.exceptions.InsufficientEnergyException;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

/**
 * Application service that executes charging session commands.
 *
 * @author Juan Diego Flores Rios
 */
@Service
public class ChargingSessionCommandServiceImpl implements ChargingSessionCommandService {
    private final ChargingSessionRepository chargingSessionRepository;
    private final ChargingStationRepository chargingStationRepository;

    public ChargingSessionCommandServiceImpl(ChargingSessionRepository chargingSessionRepository,
                                             ChargingStationRepository chargingStationRepository) {
        this.chargingSessionRepository = chargingSessionRepository;
        this.chargingStationRepository = chargingStationRepository;
    }

    /**
     * Registers a charging session in a single transaction.
     *
     * <p>Validation order: invalid data (400), missing station (404), unavailable station (409),
     * different unit (422) and insufficient energy (422). Saving the session publishes the
     * {@code ChargingSessionCreatedEvent}, whose synchronous handler reserves the station energy in the
     * same transaction. Any failure marks the transaction as rollback-only, so neither the session nor
     * the station changes are persisted, even though a {@link Result} is returned.</p>
     *
     * @param command command containing the charging session data
     * @return created charging session id or an application error
     * @throws IllegalArgumentException if the session data is invalid (HTTP 400)
     */
    @Override
    @Transactional
    public Result<Long, ApplicationError> handle(CreateChargingSessionCommand command) {
        var chargingSession = new ChargingSession(command.stationId(), command.vehiclePlate(),
                command.requestedEnergy(), command.requestedAt());

        var chargingStation = chargingStationRepository.findById(command.stationId());
        if (chargingStation.isEmpty()) {
            return Result.failure(ApplicationError.notFound("ChargingStation", command.stationId().toString()));
        }

        try {
            chargingStation.get().validateReservation(chargingSession.getRequestedEnergy());
            var savedChargingSession = chargingSessionRepository.save(chargingSession);
            return Result.success(savedChargingSession.getId());
        } catch (RuntimeException e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return Result.failure(toApplicationError(e, command));
        }
    }

    private ApplicationError toApplicationError(RuntimeException exception, CreateChargingSessionCommand command) {
        return switch (exception) {
            case ChargingStationNotFoundException e ->
                    ApplicationError.notFound("ChargingStation", command.stationId().toString());
            case ChargingStationUnavailableException e ->
                    ApplicationError.conflict("ChargingStation", e.getMessage());
            case ObjectOptimisticLockingFailureException e ->
                    ApplicationError.conflict("ChargingStation", "charging-station.unavailable");
            case EnergyUnitMismatchException e ->
                    ApplicationError.businessRuleViolation("energy-unit", e.getMessage());
            case InsufficientEnergyException e ->
                    ApplicationError.businessRuleViolation("available-energy", e.getMessage());
            default -> ApplicationError.unexpected("create-charging-session", exception.getMessage());
        };
    }
}
