package com.electromove.charging.platform.u202412124.charging.application.handlers;

import com.electromove.charging.platform.u202412124.charging.application.commands.ReserveChargingStationEnergyCommand;
import com.electromove.charging.platform.u202412124.charging.application.services.ChargingStationCommandService;
import com.electromove.charging.platform.u202412124.charging.domain.model.events.ChargingSessionCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

/**
 * Synchronous event handler for the {@link ChargingSessionCreatedEvent} domain event.
 *
 * <p>It runs inside the transaction that registers the charging session and delegates the energy
 * reservation to {@link ChargingStationCommandService}: idempotency check, revalidation, energy
 * subtraction and active session assignment. Any exception is propagated, so the session
 * registration and the station update are rolled back together.</p>
 *
 * @author Juan Diego Flores Rios
 */
@Service
@Slf4j
public class ChargingSessionCreatedEventHandler {
    private final ChargingStationCommandService chargingStationCommandService;

    /**
     * Constructor.
     *
     * @param chargingStationCommandService the charging station command service
     * @see ChargingStationCommandService
     */
    public ChargingSessionCreatedEventHandler(ChargingStationCommandService chargingStationCommandService) {
        this.chargingStationCommandService = chargingStationCommandService;
    }

    /**
     * Handles the {@link ChargingSessionCreatedEvent} synchronously.
     *
     * @param event the {@link ChargingSessionCreatedEvent} event
     */
    @EventListener
    public void on(ChargingSessionCreatedEvent event) {
        log.info("Reserving {} {} on charging station {} for charging session {}",
                event.requestedEnergy().amount(), event.requestedEnergy().unit(), event.stationId(), event.sessionId());
        var command = new ReserveChargingStationEnergyCommand(event.stationId(), event.sessionId(), event.requestedEnergy());
        chargingStationCommandService.handle(command);
    }
}
