package com.trabalho.trabalho.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.Components;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


// Aqui é onde o Swagger é configurado para a API
// e é usado para documentar a API
@Configuration
public class SwaggerConfig {
    
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API Comanda Restaurante - Unipar")
                        .version("1.0.0")
                        .description("API REST para sistema de comanda de restaurante. Desenvolvido por Jefferson Alinco como trabalho acadêmico para a Universidade Paranaense (Unipar)")
                        .contact(new Contact()
                                .name("Jefferson Alinco")
                                .email("jefferson.alinco@unipar.br")
                                .url("https://www.unipar.br")))
                .components(new Components()
                        .addSecuritySchemes("basicAuth",
                                new SecurityScheme()
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("basic")
                                        .description("Autenticação básica HTTP")));
    }
}

