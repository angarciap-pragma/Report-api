package com.onclass.report.application.service;

import com.onclass.report.domain.exception.NotFoundException;
import com.onclass.report.domain.model.BootcampReport;
import com.onclass.report.domain.port.BootcampReportRepositoryPort;
import com.onclass.report.domain.usecase.SyncBootcampParticipantsUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Slf4j
@RequiredArgsConstructor
public class SyncBootcampParticipantsService implements SyncBootcampParticipantsUseCase {

    private final BootcampReportRepositoryPort bootcampReportRepositoryPort;

    @Override
    public Mono<BootcampReport> syncParticipants(Long bootcampId, List<BootcampReport.Participant> participants) {
        return bootcampReportRepositoryPort.findLatestByBootcampId(bootcampId)
                .switchIfEmpty(Mono.error(new NotFoundException("Bootcamp report not found")))
                .flatMap(existingReport -> {
                    // Evitamos participantes repetidos por email al reconstruir el snapshot.
                    Map<String, BootcampReport.Participant> uniqueByEmail = (participants == null ? List.<BootcampReport.Participant>of() : participants)
                            .stream()
                            .collect(Collectors.toMap(
                                    participant -> participant.email().trim().toLowerCase(),
                                    Function.identity(),
                                    (left, right) -> left,
                                    java.util.LinkedHashMap::new
                            ));

                    BootcampReport updated = existingReport.withParticipants(List.copyOf(uniqueByEmail.values()));
                    return bootcampReportRepositoryPort.save(updated)
                            .doOnSuccess(saved -> log.info(
                                    "Bootcamp participants synced for bootcampId={} participantCount={}",
                                    saved.getBootcampId(),
                                    saved.getParticipantCount()
                            ));
                });
    }
}
