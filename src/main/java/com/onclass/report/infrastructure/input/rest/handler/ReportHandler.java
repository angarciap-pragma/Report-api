package com.onclass.report.infrastructure.input.rest.handler;

import com.onclass.report.domain.exception.ValidationException;
import com.onclass.report.domain.usecase.FindTopBootcampByPersonsUseCase;
import com.onclass.report.domain.usecase.RegisterBootcampReportUseCase;
import com.onclass.report.domain.usecase.SyncBootcampParticipantsUseCase;
import com.onclass.report.infrastructure.input.rest.dto.request.RegisterBootcampReportRequest;
import com.onclass.report.infrastructure.input.rest.dto.request.SyncBootcampParticipantsRequest;
import com.onclass.report.infrastructure.input.rest.mapper.ReportRestMapper;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.util.Set;

@Component
@Slf4j
@RequiredArgsConstructor
public class ReportHandler {

    private final RegisterBootcampReportUseCase registerBootcampReportUseCase;
    private final FindTopBootcampByPersonsUseCase findTopBootcampByPersonsUseCase;
    private final SyncBootcampParticipantsUseCase syncBootcampParticipantsUseCase;
    private final ReportRestMapper reportRestMapper;
    private final Validator validator;

    // HU8: registra un snapshot de reporte de bootcamp.
    public Mono<ServerResponse> registerBootcampReport(ServerRequest request) {
        log.info("HTTP POST {} - starting bootcamp report registration", request.path());

        return request.bodyToMono(RegisterBootcampReportRequest.class)
                .switchIfEmpty(Mono.error(new ValidationException("Report payload is required")))
                .flatMap(this::validateRequest)
                .map(reportRestMapper::toDomain)
                .flatMap(domainReport -> registerBootcampReportUseCase.register(
                        domainReport.getBootcampId(),
                        domainReport.getBootcampName(),
                        domainReport.getLaunchDate(),
                        domainReport.getDurationWeeks(),
                        domainReport.getParticipants(),
                        domainReport.getCapabilities()
                ))
                .map(reportRestMapper::toResponse)
                .flatMap(response -> ServerResponse.accepted()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(response));
    }

    // HU9: devuelve el bootcamp con mayor cantidad de personas.
    public Mono<ServerResponse> findTopBootcampByPersons(ServerRequest request) {
        log.info("HTTP GET {} - finding top bootcamp by persons", request.path());
        return findTopBootcampByPersonsUseCase.findTop()
                .map(reportRestMapper::toResponse)
                .flatMap(response -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(response));
    }

    // Sincroniza participantes de un bootcamp ya reportado (invocado por person-api).
    public Mono<ServerResponse> syncBootcampParticipants(ServerRequest request) {
        Long bootcampId = parseBootcampId(request.pathVariable("bootcampId"));
        log.info("HTTP PUT {} - syncing participants for bootcampId={}", request.path(), bootcampId);

        return request.bodyToMono(SyncBootcampParticipantsRequest.class)
                .switchIfEmpty(Mono.just(new SyncBootcampParticipantsRequest(java.util.List.of())))
                .flatMap(this::validateSyncParticipantsRequest)
                .flatMap(syncRequest -> syncBootcampParticipantsUseCase.syncParticipants(
                        bootcampId,
                        reportRestMapper.toParticipants(syncRequest.participants())
                ))
                .map(reportRestMapper::toResponse)
                .flatMap(response -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(response));
    }

    // Ejecuta validaciones de bean validation sobre el request.
    private Mono<RegisterBootcampReportRequest> validateRequest(RegisterBootcampReportRequest request) {
        Set<ConstraintViolation<RegisterBootcampReportRequest>> violations = validator.validate(request);
        if (violations.isEmpty()) {
            return Mono.just(request);
        }
        String message = violations.iterator().next().getMessage();
        return Mono.error(new ValidationException(message));
    }

    // Ejecuta validaciones bean validation sobre el request de sincronizacion.
    private Mono<SyncBootcampParticipantsRequest> validateSyncParticipantsRequest(SyncBootcampParticipantsRequest request) {
        Set<ConstraintViolation<SyncBootcampParticipantsRequest>> violations = validator.validate(request);
        if (violations.isEmpty()) {
            return Mono.just(request);
        }
        String message = violations.iterator().next().getMessage();
        return Mono.error(new ValidationException(message));
    }

    // Convierte path variable a long validando formato.
    private Long parseBootcampId(String rawValue) {
        try {
            Long id = Long.parseLong(rawValue);
            if (id <= 0) {
                throw new ValidationException("Bootcamp id must be greater than 0");
            }
            return id;
        } catch (NumberFormatException exception) {
            throw new ValidationException("Bootcamp id must be numeric");
        }
    }
}
