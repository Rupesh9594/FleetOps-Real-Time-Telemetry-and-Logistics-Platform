package com.fleetops.simulation.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI fleetOpsOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("FleetOps API")
                        .description(
                                "AI-Powered Digital Twin Platform for " +
                                        "Real-Time Fleet Intelligence and Predictive Logistics"
                        )
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("FleetOps Development Team")
                        )
                );
    }
}