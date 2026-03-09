package com.onclass.report.application.service;

import com.onclass.report.domain.exception.NotFoundException;
import com.onclass.report.domain.model.BootcampReport;
import com.onclass.report.domain.port.BootcampReportRepositoryPort;
import com.onclass.report.domain.usecase.FindTopBootcampByPersonsUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

@Slf4j
@RequiredArgsConstructor
public class FindTopBootcampByPersonsService implements FindTopBootcampByPersonsUseCase {

    private final BootcampReportRepositoryPort bootcampReportRepositoryPort;

    @Override
    public Mono<BootcampReport> findTop() {
        // HU9: consultamos el bootcamp con mayor cantidad de personas.
        return bootcampReportRepositoryPort.findTopByParticipantCount()
                .switchIfEmpty(Mono.error(new NotFoundException("No bootcamp reports available")))
                .doOnSuccess(report -> log.info(
                        "Top bootcamp resolved bootcampId={} participantCount={}",
                        report.getBootcampId(),
                        report.getParticipantCount()
                ));
    }
}
