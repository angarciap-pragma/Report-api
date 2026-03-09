package com.onclass.report.infrastructure.output.mongodb.adapter;

import com.onclass.report.domain.model.BootcampReport;
import com.onclass.report.domain.port.BootcampReportRepositoryPort;
import com.onclass.report.infrastructure.output.mongodb.mapper.BootcampReportDocumentMapper;
import com.onclass.report.infrastructure.output.mongodb.repository.BootcampReportReactiveRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@Slf4j
@RequiredArgsConstructor
public class BootcampReportRepositoryAdapter implements BootcampReportRepositoryPort {

    private final BootcampReportReactiveRepository bootcampReportReactiveRepository;
    private final BootcampReportDocumentMapper bootcampReportDocumentMapper;

    @Override
    public Mono<BootcampReport> save(BootcampReport report) {
        log.debug("Persisting bootcamp report for bootcampId={}", report.getBootcampId());
        return bootcampReportReactiveRepository.save(bootcampReportDocumentMapper.toDocument(report))
                .map(bootcampReportDocumentMapper::toDomain);
    }

    @Override
    public Mono<BootcampReport> findTopByParticipantCount() {
        log.debug("Finding top bootcamp by participant count");
        return bootcampReportReactiveRepository.findFirstByOrderByParticipantCountDescCreatedAtDesc()
                .map(bootcampReportDocumentMapper::toDomain);
    }

    @Override
    public Mono<BootcampReport> findLatestByBootcampId(Long bootcampId) {
        log.debug("Finding latest report by bootcampId={}", bootcampId);
        return bootcampReportReactiveRepository.findFirstByBootcampIdOrderByCreatedAtDesc(bootcampId)
                .map(bootcampReportDocumentMapper::toDomain);
    }
}
