package com.electromove.charging.platform.u202412124.charging.application.handlers;

import com.electromove.charging.platform.u202412124.charging.application.commands.SeedChargingStationsCommand;
import com.electromove.charging.platform.u202412124.charging.application.services.ChargingStationCommandService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;

/**
 * Application lifecycle handler that ensures charging stations are seeded when the application is ready.
 *
 * @author Juan Diego Flores Rios
 */
@Service
@Slf4j
public class ApplicationReadyEventHandler {
    private final ChargingStationCommandService chargingStationCommandService;

    public ApplicationReadyEventHandler(ChargingStationCommandService chargingStationCommandService) {
        this.chargingStationCommandService = chargingStationCommandService;
    }

    /**
     * Handles the Spring application-ready event and triggers charging stations seeding.
     *
     * @param event Spring Boot readiness event
     */
    @EventListener
    public void on(ApplicationReadyEvent event) {
        var applicationName = event.getApplicationContext().getId();
        log.info("Starting to verify if charging stations seeding is needed for {} at {}", applicationName, currentTimestamp());
        chargingStationCommandService.handle(new SeedChargingStationsCommand());
        log.info("Charging stations seeding verification finished for {} at {}", applicationName, currentTimestamp());
    }

    private Timestamp currentTimestamp() {
        return new Timestamp(System.currentTimeMillis());
    }
}
