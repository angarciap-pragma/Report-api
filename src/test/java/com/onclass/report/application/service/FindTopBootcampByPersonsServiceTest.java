package com.onclass.report.application.service;

import com.onclass.report.domain.exception.NotFoundException;
import com.onclass.report.domain.model.BootcampReport;
import com.onclass.report.domain.port.BootcampReportRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FindTopBootcampByPersonsServiceTest {

    @Mock
    private BootcampReportRepositoryPort bootcampReportRepositoryPort;

    private FindTopBootcampByPersonsService service;

    @BeforeEach
    void setUp() {
        service = new FindTopBootcampByPersonsService(bootcampReportRepositoryPort);
    }

    @Test
    void shouldReturnTopBootcamp() {
        BootcampReport report = BootcampReport.rehydrate(
                "abc123",
                10L,
                "Backend Java Bootcamp",
                LocalDate.parse("2026-04-01"),
                8,
                List.of(new BootcampReport.Participant(1L, "Andrea Garcia", "andrea@onclass.com")),
                List.of(),
                1,
                0,
                0,
                Instant.now()
        );

        when(bootcampReportRepositoryPort.findTopByParticipantCount()).thenReturn(Mono.just(report));

        StepVerifier.create(service.findTop())
                .expectNext(report)
                .verifyComplete();
    }

    @Test
    void shouldFailWhenNoReportsExist() {
        when(bootcampReportRepositoryPort.findTopByParticipantCount()).thenReturn(Mono.empty());

        StepVerifier.create(service.findTop())
                .expectError(NotFoundException.class)
                .verify();
    }
}
