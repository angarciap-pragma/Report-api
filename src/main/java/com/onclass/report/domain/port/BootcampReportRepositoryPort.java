package com.onclass.report.domain.port;

import com.onclass.report.domain.model.BootcampReport;
import reactor.core.publisher.Mono;

public interface BootcampReportRepositoryPort {

    Mono<BootcampReport> save(BootcampReport report);

    Mono<BootcampReport> findTopByParticipantCount();

    Mono<BootcampReport> findLatestByBootcampId(Long bootcampId);
}
