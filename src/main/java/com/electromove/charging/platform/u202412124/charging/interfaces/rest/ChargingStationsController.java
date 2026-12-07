package com.electromove.charging.platform.u202412124.charging.interfaces.rest;

import com.electromove.charging.platform.u202412124.charging.application.queries.GetAllChargingStationsQuery;
import com.electromove.charging.platform.u202412124.charging.application.services.ChargingStationQueryService;
import com.electromove.charging.platform.u202412124.charging.interfaces.rest.resources.ChargingStationResource;
import com.electromove.charging.platform.u202412124.charging.interfaces.rest.assemblers.ChargingStationResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

/**
 * The {@link ChargingStationsController} class defines the RESTful API endpoints for the charging stations.
 *
 * @author Juan Diego Flores Rios
 */
@RestController
@RequestMapping(value = "/api/v1/charging-stations", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Charging Stations", description = "Charging station query endpoints")
public class ChargingStationsController {
    private final ChargingStationQueryService chargingStationQueryService;

    /**
     * Instantiates a new {@link ChargingStationsController} instance.
     *
     * @param chargingStationQueryService The {@link ChargingStationQueryService} instance
     */
    public ChargingStationsController(ChargingStationQueryService chargingStationQueryService) {
        this.chargingStationQueryService = chargingStationQueryService;
    }

    /**
     * Get all charging stations
     *
     * @return The list of {@link ChargingStationResource} resources for all the charging stations
     */
    @GetMapping
    @Operation(
        summary = "Get all charging stations",
        description = "Retrieves all charging stations with their available energy, active session id and calculated station status."
    )
    @ApiResponses(value = {
            @ApiResponse(
                responseCode = "200",
                description = "Charging stations retrieved successfully",
                content = @Content(array = @ArraySchema(schema = @Schema(implementation = ChargingStationResource.class)))
            )
    })
    public ResponseEntity<List<ChargingStationResource>> getAllChargingStations() {
        var getAllChargingStationsQuery = new GetAllChargingStationsQuery();
        var chargingStations = chargingStationQueryService.handle(getAllChargingStationsQuery);
        var chargingStationResources = chargingStations.stream()
                .map(ChargingStationResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(chargingStationResources);
    }
}
