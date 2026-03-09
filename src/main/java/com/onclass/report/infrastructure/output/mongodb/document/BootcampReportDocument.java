package com.onclass.report.infrastructure.output.mongodb.document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "bootcamp_reports")
public class BootcampReportDocument {

    @Id
    private String id;
    private Long bootcampId;
    private String bootcampName;
    private LocalDate launchDate;
    private Integer durationWeeks;

    private List<ParticipantDocument> participants;
    private List<CapabilityDocument> capabilities;

    private Integer participantCount;
    private Integer capabilityCount;
    private Integer technologyCount;

    private Instant createdAt;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ParticipantDocument {
        private Long id;
        private String name;
        private String email;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CapabilityDocument {
        private Long id;
        private String name;
        private List<TechnologyDocument> technologies;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class TechnologyDocument {
        private Long id;
        private String name;
    }
}
