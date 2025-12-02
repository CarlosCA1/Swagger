// Configuración de OpenAPI (Swagger) para documentar la API
package org.example.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration // Marca esta clase como de configuración de Spring
public class OpenApiConfig {

    // Inyecta la versión de la aplicación desde application.properties
    @Value("${app.version}")
    private String version;

    // Inyecta el nombre de la aplicación
    @Value("${spring.application.name: Titores e alumnos}")
    private String appName;

    // Define el bean (objeto) OpenAPI para configurar Swagger
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info().title(appName) // Título de la API
                        .description("API service in Swagger framework") // Descripción
                        .version(version) // Versión de la API
                );
    }
}

