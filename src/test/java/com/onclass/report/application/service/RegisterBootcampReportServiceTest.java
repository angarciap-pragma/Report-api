package com.onclass.report.application.service;

import com.onclass.report.domain.model.BootcampReport;
import com.onclass.report.domain.port.BootcampReportRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class RegisterBootcampReportServiceTest {

    @Mock
    private BootcampReportRepositoryPort bootcampReportRepositoryPort;

    private RegisterBootcampReportService service;

    @BeforeEach
    void setUp() {
        service = new RegisterBootcampReportService(bootcampReportRepositoryPort);
    }

    @Test
    void shouldRegisterBootcampReport() {
        when(bootcampReportRepositoryPort.save(any(BootcampReport.class)))
                .thenAnswer(invocation -> Mono.just(invocation.getArgument(0)));

        StepVerifier.create(service.register(
                        10L,
                        "Backend Java Bootcamp",
                        LocalDate.parse("2026-04-01"),
                        8,
                        List.of(new BootcampReport.Participant(1L, "Andrea Garcia", "andrea@onclass.com")),
                        List.of(new BootcampReport.Capability(1L, "Backend", List.of(new BootcampReport.Technology(11L, "Java"))))
                ))
                .assertNext(report -> {
                    assertEquals(10L, report.getBootcampId());
                    assertEquals(1, report.getParticipantCount());
                    assertEquals(1, report.getCapabilityCount());
                })
                .verifyComplete();
    }
}
