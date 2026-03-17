package com.onclass.report.domain.usecase;

import com.onclass.report.domain.model.BootcampReport;
import reactor.core.publisher.Mono;

/**
 * Declara el caso de uso para obtener el bootcamp con mayor cantidad de participantes.
 */
public interface FindTopBootcampByPersonsUseCase {

    Mono<BootcampReport> findTop();
}
