package com.onclass.report.domain.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BootcampReportTest {

    @Test
    void shouldCalculateCountsFromEmbeddedData() {
        BootcampReport report = BootcampReport.createNew(
                10L,
                "Backend Java Bootcamp",
                LocalDate.parse("2026-04-01"),
                8,
                List.of(
                        new BootcampReport.Participant(1L, "Andrea Garcia", "andrea@onclass.com"),
                        new BootcampReport.Participant(2L, "John Doe", "john@onclass.com")
                ),
                List.of(
                        new BootcampReport.Capability(
                                1L,
                                "Backend Developer",
                                List.of(
                                        new BootcampReport.Technology(11L, "Java"),
                                        new BootcampReport.Technology(12L, "Spring Boot")
                                )
                        ),
                        new BootcampReport.Capability(
                                2L,
                                "DevOps",
                                List.of(
                                        new BootcampReport.Technology(12L, "Spring Boot"),
                                        new BootcampReport.Technology(13L, "Docker")
                                )
                        )
                )
        );

        assertEquals(2, report.getParticipantCount());
        assertEquals(2, report.getCapabilityCount());
        assertEquals(3, report.getTechnologyCount());
    }
}
