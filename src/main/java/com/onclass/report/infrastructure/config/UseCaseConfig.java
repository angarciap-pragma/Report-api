package com.onclass.report.infrastructure.config;

import com.onclass.report.application.service.FindTopBootcampByPersonsService;
import com.onclass.report.application.service.RegisterBootcampReportService;
import com.onclass.report.application.service.SyncBootcampParticipantsService;
import com.onclass.report.domain.port.BootcampReportRepositoryPort;
import com.onclass.report.domain.usecase.FindTopBootcampByPersonsUseCase;
import com.onclass.report.domain.usecase.RegisterBootcampReportUseCase;
import com.onclass.report.domain.usecase.SyncBootcampParticipantsUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

    // Expone HU8 para registrar snapshots de reporte.
    @Bean
    public RegisterBootcampReportUseCase registerBootcampReportUseCase(
            BootcampReportRepositoryPort bootcampReportRepositoryPort
    ) {
        return new RegisterBootcampReportService(bootcampReportRepositoryPort);
    }

    // Expone HU9 para consultar bootcamp top por inscritos.
    @Bean
    public FindTopBootcampByPersonsUseCase findTopBootcampByPersonsUseCase(
            BootcampReportRepositoryPort bootcampReportRepositoryPort
    ) {
        return new FindTopBootcampByPersonsService(bootcampReportRepositoryPort);
    }

    // Expone HU9 complemento: sincronizar participantes del bootcamp reportado.
    @Bean
    public SyncBootcampParticipantsUseCase syncBootcampParticipantsUseCase(
            BootcampReportRepositoryPort bootcampReportRepositoryPort
    ) {
        return new SyncBootcampParticipantsService(bootcampReportRepositoryPort);
    }
}
