package com.onclass.report.domain.usecase;

import com.onclass.report.domain.model.BootcampReport;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.util.List;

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
