package org.core.api.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.responses.ApiResponse;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI ticTacToeOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Server API")
                        .description("API Rest Template. " +
                                "Restul API Template using Spring Boot with Postgres")
                        .version("v0.1.0")
                        .license(new License()
                                .name("MIT License")
                                .url("https://github.com/Baku-Stark/API_RESTFUL_TEMPLATE_1/blob/main/LICENSE"))
                        .contact(new Contact()
                                .name("Wallace Freitas 'Baku-Stark'")
                                .url("https://github.com/Baku-Stark")
                                .email("wallacefmds360@outlook.com")))
                .externalDocs(new io.swagger.v3.oas.models.ExternalDocumentation()
                        .description("GitHub Repository Project")
                        .url("https://github.com/Baku-Stark/API_RESTFUL_TEMPLATE_1"))
                .components(new Components()
                        // Basic Auth
                        .addSecuritySchemes("basicAuth",
                                new SecurityScheme()
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("basic")
                                        .description("Basic Authentication (username:password) - Use for initial testing."))
                        // JWT Bearer (main for OAuth2 / Authorization Server)
                        .addSecuritySchemes("bearerAuth",
                                new SecurityScheme()
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                                        .description("JWT Bearer Token obtained via OAuth2 Authorization Server")))
                // Applies globally (can be overridden by @Operation in controllers)
                .addSecurityItem(new SecurityRequirement().addList("bearerAuth"))
                .addSecurityItem(new SecurityRequirement().addList("basicAuth"));
    }

    @Bean
    public OpenApiCustomizer globalResponsesCustomizer() {
        return openApi -> openApi.getPaths().values().forEach(pathItem ->
                pathItem.readOperations().forEach(operation -> {
                    var responses = operation.getResponses();

                    // Add common answers if none exist.
                    if (!responses.containsKey("200")) {
                        responses.addApiResponse("200", createApiResponse("Successful operation"));
                    }
                    if (!responses.containsKey("201")) {
                        responses.addApiResponse("201", createApiResponse("Resource successfully created"));
                    }
                    if (!responses.containsKey("204")) {
                        responses.addApiResponse("204", createApiResponse("Resource successfully deleted"));
                    }
                    if (!responses.containsKey("400")) {
                        responses.addApiResponse("400", createApiResponse("Bad Request"));
                    }
                    if (!responses.containsKey("401")) {
                        responses.addApiResponse("401", createApiResponse("Unauthorized / Invalid or missing token"));
                    }
                    if (!responses.containsKey("403")) {
                        responses.addApiResponse("403", createApiResponse("Access prohibited / No permission"));
                    }
                    if (!responses.containsKey("404")) {
                        responses.addApiResponse("404", createApiResponse("Not Found..."));
                    }
                    if (!responses.containsKey("500")) {
                        responses.addApiResponse("500", createApiResponse("Internal Server Error"));
                    }
                })
        );
    }

    private ApiResponse createApiResponse(String description) {
        return new ApiResponse().description(description);
    }
}