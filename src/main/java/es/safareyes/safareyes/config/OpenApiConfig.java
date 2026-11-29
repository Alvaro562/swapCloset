package es.safareyes.safareyes.config;
import org.springframework.context.annotation.*;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.security.*;
@Configuration
public class OpenApiConfig {
    @Bean public OpenAPI swapClosetApi() {
        return new OpenAPI().info(new Info().title("SwapCloset API").version("1.0")
            .description("API de intercambio y prestamo de ropa"))
            .components(new Components().addSecuritySchemes("bearerAuth", new SecurityScheme()
                .type(SecurityScheme.Type.HTTP).scheme("bearer").bearerFormat("JWT")))
            .addSecurityItem(new SecurityRequirement().addList("bearerAuth"));
    }
}
