package com.onclass.report.infrastructure.output.mongodb.repository;

import com.onclass.report.infrastructure.output.mongodb.document.BootcampReportDocument;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Mono;

public interface BootcampReportReactiveRepository extends ReactiveMongoRepository<BootcampReportDocument, String> {

    Mono<BootcampReportDocument> findFirstByOrderByParticipantCountDescCreatedAtDesc();

    Mono<BootcampReportDocument> findFirstByBootcampIdOrderByCreatedAtDesc(Long bootcampId);
}
