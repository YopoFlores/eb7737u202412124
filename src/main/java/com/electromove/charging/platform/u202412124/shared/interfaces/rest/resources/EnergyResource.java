package com.electromove.charging.platform.u202412124.shared.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

/**
 * Energy resource used in requests and responses.
 *
 * @author Juan Diego Flores Rios
 */
@Schema(name = "Energy", description = "Amount of energy with its unit", example = "{\"amount\": 25.0, \"unit\": \"KWH\"}")
public record EnergyResource(
    @Schema(description = "Energy amount, up to two decimals", example = "25.0")
    BigDecimal amount,

    @Schema(description = "Energy unit", example = "KWH", allowableValues = {"KWH", "WH"})
    String unit
) {
}
