package com.onclass.report.application.service;

import com.onclass.report.domain.model.BootcampReport;
import com.onclass.report.domain.port.BootcampReportRepositoryPort;
import com.onclass.report.domain.usecase.RegisterBootcampReportUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@RequiredArgsConstructor
/**
 * Implementa el caso de uso que registra snapshots de reportes de bootcamp.
 */
public class RegisterBootcampReportService implements RegisterBootcampReportUseCase {

    private final BootcampReportRepositoryPort bootcampReportRepositoryPort;

    @Override
    public Mono<BootcampReport> register(
            Long bootcampId,
            String bootcampName,
            LocalDate launchDate,
            Integer durationWeeks,
            List<BootcampReport.Participant> participants,
            List<BootcampReport.Capability> capabilities
    ) {
        return Mono.defer(() -> {
            // Construimos el agregado de reporte con contadores derivados para HU8.
            BootcampReport report = BootcampReport.createNew(
                    bootcampId,
                    bootcampName,
                    launchDate,
                    durationWeeks,
                    participants,
                    capabilities
            );

            log.info(
                    "Registering report for bootcampId={} participantCount={} capabilityCount={} technologyCount={}",
                    report.getBootcampId(),
                    report.getParticipantCount(),
                    report.getCapabilityCount(),
                    report.getTechnologyCount()
            );

            return bootcampReportRepositoryPort.save(report)
                    .doOnSuccess(saved -> log.info("Report persisted with id={} for bootcampId={}", saved.getId(), saved.getBootcampId()));
        });
    }
}
