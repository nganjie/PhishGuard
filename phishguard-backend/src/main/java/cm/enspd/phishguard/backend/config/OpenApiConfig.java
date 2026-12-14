package cm.enspd.phishguard.backend.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Spécification OpenAPI publiée par springdoc : /v3/api-docs et /swagger-ui.html. */
@Configuration
public class OpenApiConfig {

    @Bean
    OpenAPI documentationApi() {
        return new OpenAPI()
                .info(new Info().title("PhishGuard API").version("v1")
                        .description("Détection des URL de phishing en temps réel, pilotée par les modèles."))
                .components(new Components().addSecuritySchemes("jwt",
                        new SecurityScheme().type(SecurityScheme.Type.HTTP).scheme("bearer").bearerFormat("JWT")));
    }
}
