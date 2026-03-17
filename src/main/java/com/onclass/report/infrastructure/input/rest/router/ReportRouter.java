package com.onclass.report.infrastructure.input.rest.router;

import com.onclass.report.infrastructure.input.rest.dto.request.RegisterBootcampReportRequest;
import com.onclass.report.infrastructure.input.rest.dto.request.SyncBootcampParticipantsRequest;
import com.onclass.report.infrastructure.input.rest.dto.response.BootcampReportResponse;
import com.onclass.report.infrastructure.input.rest.dto.response.ErrorResponse;
import com.onclass.report.infrastructure.input.rest.handler.ReportHandler;
import com.onclass.report.infrastructure.input.rest.routes.ReportRoutes;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springdoc.core.annotations.RouterOperation;
import org.springdoc.core.annotations.RouterOperations;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.GET;
import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RequestPredicates.PUT;

/**
 * Configura las rutas funcionales y la documentacion OpenAPI del microservicio de reportes.
 */
@Configuration
public class ReportRouter {

    @Bean
    @RouterOperations({
            @RouterOperation(
                    path = ReportRoutes.BASE_PATH,
                    method = RequestMethod.POST,
                    operation = @Operation(
                            operationId = "registerBootcampReport",
                            summary = "Register bootcamp report",
                            description = "Stores a bootcamp report snapshot for metrics (HU8)",
                            requestBody = @RequestBody(
                                    required = true,
                                    description = "Payload to persist a bootcamp report snapshot",
                                    content = @Content(schema = @Schema(implementation = RegisterBootcampReportRequest.class))
                            ),
                            responses = {
                                    @ApiResponse(
                                            responseCode = "202",
                                            description = "Report accepted and persisted",
                                            content = @Content(schema = @Schema(implementation = BootcampReportResponse.class))
                                    ),
                                    @ApiResponse(
                                            responseCode = "400",
                                            description = "Invalid payload",
                                            content = @Content(schema = @Schema(implementation = ErrorResponse.class))
                                    )
                            }
                    )
            ),
            @RouterOperation(
                    path = ReportRoutes.TOP_BY_PERSONS_PATH,
                    method = RequestMethod.GET,
                    operation = @Operation(
                            operationId = "findTopBootcampByPersons",
                            summary = "Get top bootcamp by persons",
                            description = "Returns the bootcamp with the highest enrolled participant count (HU9)",
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Top bootcamp report",
                                            content = @Content(schema = @Schema(implementation = BootcampReportResponse.class))
                                    ),
                                    @ApiResponse(
                                            responseCode = "404",
                                            description = "No reports available",
                                            content = @Content(schema = @Schema(implementation = ErrorResponse.class))
                                    )
                            }
                    )
            ),
            @RouterOperation(
                    path = ReportRoutes.SYNC_PARTICIPANTS_PATH,
                    method = RequestMethod.PUT,
                    operation = @Operation(
                            operationId = "syncBootcampParticipants",
                            summary = "Sync bootcamp participants",
                            description = "Updates the participant snapshot of an existing bootcamp report",
                            requestBody = @RequestBody(
                                    required = true,
                                    description = "Payload with current participants enrolled in the bootcamp",
                                    content = @Content(schema = @Schema(implementation = SyncBootcampParticipantsRequest.class))
                            ),
                            responses = {
                                    @ApiResponse(
                                            responseCode = "202",
                                            description = "Participants synchronized",
                                            content = @Content(schema = @Schema(implementation = BootcampReportResponse.class))
                                    ),
                                    @ApiResponse(
                                            responseCode = "400",
                                            description = "Invalid payload",
                                            content = @Content(schema = @Schema(implementation = ErrorResponse.class))
                                    ),
                                    @ApiResponse(
                                            responseCode = "404",
                                            description = "Bootcamp report not found",
                                            content = @Content(schema = @Schema(implementation = ErrorResponse.class))
                                    )
                            }
                    )
            )
    })
    public RouterFunction<ServerResponse> reportRoutes(ReportHandler reportHandler) {
        return RouterFunctions
                .route(POST(ReportRoutes.BASE_PATH), reportHandler::registerBootcampReport)
                .andRoute(GET(ReportRoutes.TOP_BY_PERSONS_PATH), reportHandler::findTopBootcampByPersons)
                .andRoute(PUT(ReportRoutes.SYNC_PARTICIPANTS_PATH), reportHandler::syncBootcampParticipants);
    }
}
