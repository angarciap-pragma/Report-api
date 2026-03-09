package com.onclass.report.infrastructure.input.rest.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Schema(description = "Bootcamp report response")
public record BootcampReportResponse(
        String id,
        Long bootcampId,
        String bootcampName,
        LocalDate launchDate,
        Integer durationWeeks,
        Integer participantCount,
        Integer capabilityCount,
        Integer technologyCount,
        List<ParticipantResponse> participants,
        List<CapabilityResponse> capabilities,
        Instant createdAt
) {
    public record ParticipantResponse(Long id, String name, String email) {
    }

    public record CapabilityResponse(Long id, String name, List<TechnologyResponse> technologies) {
    }

    public record TechnologyResponse(Long id, String name) {
    }
}
