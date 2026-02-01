package com.doodle.mini.infrastructure.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springdoc.core.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI createOpenApi() {
        return  new OpenAPI()
                .components(new Components())
                .info(createInfo());
    }

    @Bean
    public GroupedOpenApi createGroupedOpenApi() {
        return GroupedOpenApi.builder()
                .group("Mini Doodle Api")
                .packagesToScan("com.doodle.mini.infrastructure.in.resources")
                .build();
    }

    private Info createInfo() {
        return new Info()
                .title("Mini Doodle Api")
                .version("1.0.0")
                .description("Doodle API")
                .termsOfService("test")
                .license(new License()
                        .name("Test")
                )
                .contact(new Contact()
                        .name("Lewis")
                        .email("gasper_lf@hotmail.com")
                        .url("https://github.com/gasperlf/blood_banks")
                )
                ;
    }
}
