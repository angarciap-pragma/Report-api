package com.onclass.report.infrastructure.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Report API",
                version = "1.0.0",
                description = "Reactive microservice for bootcamp reports and metrics",
                contact = @Contact(name = "On-Class")
        )
)
public class OpenApiConfig {
}
