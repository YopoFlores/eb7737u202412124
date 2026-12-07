package com.electromove.charging.platform.u202412124.charging.interfaces.rest;

import com.electromove.charging.platform.u202412124.charging.application.services.ChargingSessionCommandService;
import com.electromove.charging.platform.u202412124.charging.application.queries.GetChargingSessionByIdQuery;
import com.electromove.charging.platform.u202412124.charging.application.services.ChargingSessionQueryService;
import com.electromove.charging.platform.u202412124.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u202412124.charging.interfaces.rest.resources.ChargingSessionResource;
import com.electromove.charging.platform.u202412124.charging.interfaces.rest.resources.CreateChargingSessionResource;
import com.electromove.charging.platform.u202412124.charging.interfaces.rest.assemblers.ChargingSessionResourceFromEntityAssembler;
import com.electromove.charging.platform.u202412124.charging.interfaces.rest.assemblers.CreateChargingSessionCommandFromResourceAssembler;
import com.electromove.charging.platform.u202412124.shared.application.result.ApplicationError;
import com.electromove.charging.platform.u202412124.shared.application.result.Result;
import com.electromove.charging.platform.u202412124.shared.interfaces.rest.transform.ResponseEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

/**
 * The {@link ChargingSessionsController} class defines the RESTful API endpoints for the charging sessions.
 *
 * @author Juan Diego Flores Rios
 */
@RestController
@RequestMapping(value = "/api/v1/charging-sessions", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Charging Sessions", description = "Charging session registration endpoints")
public class ChargingSessionsController {
    private final ChargingSessionCommandService chargingSessionCommandService;
    private final ChargingSessionQueryService chargingSessionQueryService;

    /**
     * Instantiates a new {@link ChargingSessionsController} instance.
     *
     * @param chargingSessionCommandService The {@link ChargingSessionCommandService} instance
     * @param chargingSessionQueryService   The {@link ChargingSessionQueryService} instance
     */
    public ChargingSessionsController(ChargingSessionCommandService chargingSessionCommandService,
                                      ChargingSessionQueryService chargingSessionQueryService) {
        this.chargingSessionCommandService = chargingSessionCommandService;
        this.chargingSessionQueryService = chargingSessionQueryService;
    }

    /**
     * Register a new charging session
     *
     * <p>The command service commits the transaction before returning, so the 201 response is only
     * produced after the session and the station update are confirmed.</p>
     *
     * @param resource The {@link CreateChargingSessionResource} instance
     * @return The {@link ChargingSessionResource} resource for the created charging session, or an error response
     */
    @PostMapping
    @Operation(
        summary = "Register a new charging session",
        description = "Registers a PENDING charging session, reserves the requested energy and occupies the station connector in a single transaction."
    )
    @ApiResponses(value = {
            @ApiResponse(
                responseCode = "201",
                description = "Charging session created successfully",
                content = @Content(schema = @Schema(implementation = ChargingSessionResource.class))
            ),
            @ApiResponse(responseCode = "400", description = "Invalid input data, future date or non positive energy",
                content = @Content(schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(responseCode = "404", description = "Charging station not found",
                content = @Content(schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(responseCode = "409", description = "Charging station unavailable or concurrent modification",
                content = @Content(schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(responseCode = "422", description = "Different energy unit or insufficient available energy",
                content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    })
    public ResponseEntity<?> createChargingSession(@RequestBody CreateChargingSessionResource resource) {
        var createChargingSessionCommand = CreateChargingSessionCommandFromResourceAssembler.toCommandFromResource(resource);
        var result = chargingSessionCommandService.handle(createChargingSessionCommand)
                .flatMap(chargingSessionId -> chargingSessionQueryService.handle(new GetChargingSessionByIdQuery(chargingSessionId))
                        .<Result<ChargingSession, ApplicationError>>map(Result::success)
                        .orElseGet(() -> Result.failure(
                                ApplicationError.notFound("ChargingSession", chargingSessionId.toString())
                        )));

        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                ChargingSessionResourceFromEntityAssembler::toResourceFromEntity,
                HttpStatus.CREATED
        );
    }
}
