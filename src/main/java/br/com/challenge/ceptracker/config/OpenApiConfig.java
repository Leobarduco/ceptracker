package br.com.challenge.ceptracker.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI cepTrackerOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("CEP Tracker API")
                        .version("v1")
                        .description("API para consulta de CEP e registro de histórico."));
    }
}
