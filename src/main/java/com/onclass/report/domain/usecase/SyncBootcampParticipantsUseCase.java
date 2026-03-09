package com.onclass.report.domain.usecase;

import com.onclass.report.domain.model.BootcampReport;
import reactor.core.publisher.Mono;

import java.util.List;

public interface SyncBootcampParticipantsUseCase {

    Mono<BootcampReport> syncParticipants(Long bootcampId, List<BootcampReport.Participant> participants);
}
