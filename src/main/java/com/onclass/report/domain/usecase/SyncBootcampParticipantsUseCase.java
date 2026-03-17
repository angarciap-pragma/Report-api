package com.onclass.report.domain.usecase;

import com.onclass.report.domain.model.BootcampReport;
import reactor.core.publisher.Mono;

import java.util.List;

/**
 * Declara el caso de uso para sincronizar participantes en un reporte existente.
 */
public interface SyncBootcampParticipantsUseCase {

    Mono<BootcampReport> syncParticipants(Long bootcampId, List<BootcampReport.Participant> participants);
}
