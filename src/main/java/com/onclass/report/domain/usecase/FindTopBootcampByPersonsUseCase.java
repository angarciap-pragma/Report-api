package com.onclass.report.domain.usecase;

import com.onclass.report.domain.model.BootcampReport;
import reactor.core.publisher.Mono;

public interface FindTopBootcampByPersonsUseCase {

    Mono<BootcampReport> findTop();
}
