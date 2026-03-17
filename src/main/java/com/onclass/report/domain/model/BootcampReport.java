package com.onclass.report.domain.model;

import com.onclass.report.domain.exception.ValidationException;
import lombok.Getter;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

/**
 * Representa la entidad de dominio que consolida la informacion reportada de un bootcamp.
 */
@Getter
public class BootcampReport {

    private final String id;
    private final Long bootcampId;
    private final String bootcampName;
    private final LocalDate launchDate;
    private final Integer durationWeeks;
    private final List<Participant> participants;
    private final List<Capability> capabilities;
    private final Integer participantCount;
    private final Integer capabilityCount;
    private final Integer technologyCount;
    private final Instant createdAt;

    private BootcampReport(
            String id,
            Long bootcampId,
            String bootcampName,
            LocalDate launchDate,
            Integer durationWeeks,
            List<Participant> participants,
            List<Capability> capabilities,
            Instant createdAt
    ) {
        this.id = id;
        this.bootcampId = validateBootcampId(bootcampId);
        this.bootcampName = validateBootcampName(bootcampName);
        this.launchDate = validateLaunchDate(launchDate);
        this.durationWeeks = validateDurationWeeks(durationWeeks);
        this.participants = List.copyOf(participants == null ? List.of() : participants);
        this.capabilities = List.copyOf(capabilities == null ? List.of() : capabilities);
        this.participantCount = this.participants.size();
        this.capabilityCount = this.capabilities.size();
        this.technologyCount = this.capabilities.stream()
                .flatMap(capability -> capability.technologies().stream())
                .map(Technology::id)
                .distinct()
                .toList()
                .size();
        this.createdAt = createdAt == null ? Instant.now() : createdAt;
    }

    // Factory para crear un reporte nuevo desde HU8.
    public static BootcampReport createNew(
            Long bootcampId,
            String bootcampName,
            LocalDate launchDate,
            Integer durationWeeks,
            List<Participant> participants,
            List<Capability> capabilities
    ) {
        return new BootcampReport(
                null,
                bootcampId,
                bootcampName,
                launchDate,
                durationWeeks,
                participants,
                capabilities,
                Instant.now()
        );
    }

    // Factory para reconstruir reporte desde MongoDB.
    public static BootcampReport rehydrate(
            String id,
            Long bootcampId,
            String bootcampName,
            LocalDate launchDate,
            Integer durationWeeks,
            List<Participant> participants,
            List<Capability> capabilities,
            Integer participantCount,
            Integer capabilityCount,
            Integer technologyCount,
            Instant createdAt
    ) {
        BootcampReport report = new BootcampReport(
                id,
                bootcampId,
                bootcampName,
                launchDate,
                durationWeeks,
                participants,
                capabilities,
                createdAt
        );

        // Verificamos consistencia de contadores persistidos contra datos embebidos.
        if (participantCount != null && !participantCount.equals(report.getParticipantCount())) {
            throw new ValidationException("Participant count does not match embedded participants");
        }
        if (capabilityCount != null && !capabilityCount.equals(report.getCapabilityCount())) {
            throw new ValidationException("Capability count does not match embedded capabilities");
        }
        if (technologyCount != null && !technologyCount.equals(report.getTechnologyCount())) {
            throw new ValidationException("Technology count does not match embedded technologies");
        }

        return report;
    }

    // Retorna una copia del reporte actualizando la lista de participantes (sin perder metadata).
    public BootcampReport withParticipants(List<Participant> participants) {
        return new BootcampReport(
                id,
                bootcampId,
                bootcampName,
                launchDate,
                durationWeeks,
                participants == null ? List.of() : participants,
                capabilities,
                createdAt
        );
    }

    private static Long validateBootcampId(Long bootcampId) {
        if (bootcampId == null || bootcampId <= 0) {
            throw new ValidationException("Bootcamp id must be greater than 0");
        }
        return bootcampId;
    }

    private static String validateBootcampName(String bootcampName) {
        if (bootcampName == null || bootcampName.trim().isEmpty()) {
            throw new ValidationException("Bootcamp name is required");
        }
        return bootcampName.trim();
    }

    private static LocalDate validateLaunchDate(LocalDate launchDate) {
        if (launchDate == null) {
            throw new ValidationException("Bootcamp launchDate is required");
        }
        return launchDate;
    }

    private static Integer validateDurationWeeks(Integer durationWeeks) {
        if (durationWeeks == null || durationWeeks <= 0) {
            throw new ValidationException("Bootcamp durationWeeks must be greater than 0");
        }
        return durationWeeks;
    }

    public record Participant(Long id, String name, String email) {
    }

    public record Capability(Long id, String name, List<Technology> technologies) {
    }

    public record Technology(Long id, String name) {
    }
}
