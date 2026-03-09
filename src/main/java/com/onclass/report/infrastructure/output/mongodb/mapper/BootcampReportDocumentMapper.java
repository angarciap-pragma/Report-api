package com.onclass.report.infrastructure.output.mongodb.mapper;

import com.onclass.report.domain.model.BootcampReport;
import com.onclass.report.infrastructure.output.mongodb.document.BootcampReportDocument;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BootcampReportDocumentMapper {

    // Convierte agregado de dominio a documento MongoDB.
    public BootcampReportDocument toDocument(BootcampReport report) {
        return new BootcampReportDocument(
                report.getId(),
                report.getBootcampId(),
                report.getBootcampName(),
                report.getLaunchDate(),
                report.getDurationWeeks(),
                report.getParticipants().stream()
                        .map(participant -> new BootcampReportDocument.ParticipantDocument(
                                participant.id(),
                                participant.name(),
                                participant.email()
                        ))
                        .toList(),
                report.getCapabilities().stream()
                        .map(capability -> new BootcampReportDocument.CapabilityDocument(
                                capability.id(),
                                capability.name(),
                                capability.technologies().stream()
                                        .map(technology -> new BootcampReportDocument.TechnologyDocument(
                                                technology.id(),
                                                technology.name()
                                        ))
                                        .toList()
                        ))
                        .toList(),
                report.getParticipantCount(),
                report.getCapabilityCount(),
                report.getTechnologyCount(),
                report.getCreatedAt()
        );
    }

    // Convierte documento MongoDB a agregado de dominio.
    public BootcampReport toDomain(BootcampReportDocument document) {
        List<BootcampReportDocument.ParticipantDocument> participants = document.getParticipants() == null
                ? List.of()
                : document.getParticipants();

        List<BootcampReportDocument.CapabilityDocument> capabilities = document.getCapabilities() == null
                ? List.of()
                : document.getCapabilities();

        return BootcampReport.rehydrate(
                document.getId(),
                document.getBootcampId(),
                document.getBootcampName(),
                document.getLaunchDate(),
                document.getDurationWeeks(),
                participants.stream()
                        .map(participant -> new BootcampReport.Participant(
                                participant.getId(),
                                participant.getName(),
                                participant.getEmail()
                        ))
                        .toList(),
                capabilities.stream()
                        .map(capability -> new BootcampReport.Capability(
                                capability.getId(),
                                capability.getName(),
                                (capability.getTechnologies() == null ? List.<BootcampReportDocument.TechnologyDocument>of() : capability.getTechnologies()).stream()
                                        .map(technology -> new BootcampReport.Technology(
                                                technology.getId(),
                                                technology.getName()
                                        ))
                                        .toList()
                        ))
                        .toList(),
                document.getParticipantCount(),
                document.getCapabilityCount(),
                document.getTechnologyCount(),
                document.getCreatedAt()
        );
    }
}
