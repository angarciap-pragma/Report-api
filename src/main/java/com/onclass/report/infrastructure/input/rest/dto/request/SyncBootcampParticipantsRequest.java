package com.onclass.report.infrastructure.input.rest.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.List;

public record SyncBootcampParticipantsRequest(
        @Schema(description = "Participants currently enrolled in bootcamp")
        @Valid List<ParticipantRequest> participants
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
}
