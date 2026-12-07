package com.electromove.charging.platform.u202412124.charging.interfaces.rest.assemblers;

import com.electromove.charging.platform.u202412124.charging.application.commands.CreateChargingSessionCommand;
import com.electromove.charging.platform.u202412124.charging.interfaces.rest.resources.CreateChargingSessionResource;
import com.electromove.charging.platform.u202412124.shared.interfaces.rest.transform.EnergyAssembler;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

/**
 * Assembler to convert a CreateChargingSessionResource to a CreateChargingSessionCommand.
 *
 * @author Juan Diego Flores Rios
 */
public class CreateChargingSessionCommandFromResourceAssembler {
    /**
     * Strict date and time formatter for the pattern {@code yyyy-MM-dd HH:mm:ss}.
     */
    public static final DateTimeFormatter REQUESTED_AT_FORMATTER =
            DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm:ss").withResolverStyle(ResolverStyle.STRICT);

    /**
     * Converts a CreateChargingSessionResource to a CreateChargingSessionCommand.
     *
     * @param resource The {@link CreateChargingSessionResource} resource to convert.
     * @return The {@link CreateChargingSessionCommand} command that results from the conversion.
     * @throws IllegalArgumentException if a value is missing or invalid.
     */
    public static CreateChargingSessionCommand toCommandFromResource(CreateChargingSessionResource resource) {
        return new CreateChargingSessionCommand(
                resource.stationId(),
                resource.vehiclePlate(),
                EnergyAssembler.toValueObjectFromResource(resource.requestedEnergy()),
                toRequestedAt(resource.requestedAt()));
    }

    private static LocalDateTime toRequestedAt(String requestedAt) {
        if (requestedAt == null || requestedAt.isBlank())
            throw new IllegalArgumentException("charging-session.requested-at.required");
        try {
            return LocalDateTime.parse(requestedAt, REQUESTED_AT_FORMATTER);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("charging-session.requested-at.invalid-format");
        }
    }
}
