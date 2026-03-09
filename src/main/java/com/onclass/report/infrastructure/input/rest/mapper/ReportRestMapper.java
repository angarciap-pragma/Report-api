package com.onclass.report.infrastructure.input.rest.mapper;

import com.onclass.report.domain.model.BootcampReport;
import com.onclass.report.infrastructure.input.rest.dto.request.RegisterBootcampReportRequest;
import com.onclass.report.infrastructure.input.rest.dto.request.SyncBootcampParticipantsRequest;
import com.onclass.report.infrastructure.input.rest.dto.response.BootcampReportResponse;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ReportRestMapper {

    // Convierte DTO HTTP en agregado de dominio para HU8.
    public BootcampReport toDomain(RegisterBootcampReportRequest request) {
        List<BootcampReport.Participant> participants = request.participants() == null
                ? List.of()
                : request.participants().stream()
                .map(participant -> new BootcampReport.Participant(participant.id(), participant.name(), participant.email()))
                .toList();

        List<BootcampReport.Capability> capabilities = request.capabilities() == null
                ? List.of()
                : request.capabilities().stream()
                .map(capability -> new BootcampReport.Capability(
                        capability.id(),
                        capability.name(),
                        capability.technologies() == null
                                ? List.of()
                                : capability.technologies().stream()
                                .map(technology -> new BootcampReport.Technology(technology.id(), technology.name()))
                                .toList()
                ))
                .toList();

        return BootcampReport.createNew(
                request.bootcampId(),
                request.bootcampName(),
                request.launchDate(),
                request.durationWeeks(),
                participants,
                capabilities
        );
    }

    // Convierte lista de participantes HTTP a participantes de dominio.
    public List<BootcampReport.Participant> toParticipants(List<SyncBootcampParticipantsRequest.ParticipantRequest> participants) {
        if (participants == null) {
            return List.of();
        }

        return participants.stream()
                .map(participant -> new BootcampReport.Participant(
                        participant.id(),
                        participant.name(),
                        participant.email()
                ))
                .toList();
    }

    // Convierte agregado de dominio en DTO de salida para HU8 y HU9.
    public BootcampReportResponse toResponse(BootcampReport report) {
        return new BootcampReportResponse(
                report.getId(),
                report.getBootcampId(),
                report.getBootcampName(),
                report.getLaunchDate(),
                report.getDurationWeeks(),
                report.getParticipantCount(),
                report.getCapabilityCount(),
                report.getTechnologyCount(),
                report.getParticipants().stream()
                        .map(participant -> new BootcampReportResponse.ParticipantResponse(
                                participant.id(),
                                participant.name(),
                                participant.email()
                        ))
                        .toList(),
                report.getCapabilities().stream()
                        .map(capability -> new BootcampReportResponse.CapabilityResponse(
                                capability.id(),
                                capability.name(),
                                capability.technologies().stream()
                                        .map(technology -> new BootcampReportResponse.TechnologyResponse(
                                                technology.id(),
                                                technology.name()
                                        ))
                                        .toList()
                        ))
                        .toList(),
                report.getCreatedAt()
        );
    }
}
