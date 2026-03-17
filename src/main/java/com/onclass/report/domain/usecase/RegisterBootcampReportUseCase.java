package com.onclass.report.domain.usecase;

import com.onclass.report.domain.model.BootcampReport;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.util.List;

/**
 * Declara el caso de uso para registrar snapshots de reportes de bootcamp.
 */
public interface RegisterBootcampReportUseCase {

    Mono<BootcampReport> register(
            Long bootcampId,
            String bootcampName,
            LocalDate launchDate,
            Integer durationWeeks,
            List<BootcampReport.Participant> participants,
            List<BootcampReport.Capability> capabilities
    );
}
