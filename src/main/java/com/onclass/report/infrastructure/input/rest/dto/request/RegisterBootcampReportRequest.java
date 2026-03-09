package com.onclass.report.infrastructure.input.rest.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;
import java.util.List;

public record RegisterBootcampReportRequest(
        @Schema(description = "Unique bootcamp identifier", example = "10")
        @NotNull @Positive Long bootcampId,

        @Schema(description = "Bootcamp name", example = "Backend Java Bootcamp")
        @NotBlank String bootcampName,

        @Schema(description = "Bootcamp launch date", example = "2026-04-01")
        @NotNull LocalDate launchDate,

        @Schema(description = "Bootcamp duration in weeks", example = "8")
        @NotNull @Positive Integer durationWeeks,

        @Schema(description = "Participants enrolled in this bootcamp")
        @Valid List<ParticipantRequest> participants,

        @Schema(description = "Capabilities covered by this bootcamp")
        @Valid List<CapabilityRequest> capabilities
) {
    public record ParticipantRequest(
            @Schema(description = "Participant id", example = "101")
            @NotNull @Positive Long id,
            @Schema(description = "Participant full name", example = "Andrea Garcia")
            @NotBlank String name,
            @Schema(description = "Participant email", example = "andrea@onclass.com")
            @NotBlank String email
    ) {
    }

    public record CapabilityRequest(
            @Schema(description = "Capability id", example = "2")
            @NotNull @Positive Long id,
            @Schema(description = "Capability name", example = "Backend Developer")
            @NotBlank String name,
            @Schema(description = "Technologies associated with this capability")
            @Valid List<TechnologyRequest> technologies
    ) {
    }

    public record TechnologyRequest(
            @Schema(description = "Technology id", example = "5")
            @NotNull @Positive Long id,
            @Schema(description = "Technology name", example = "Spring Boot")
            @NotBlank String name
    ) {
    }
}
