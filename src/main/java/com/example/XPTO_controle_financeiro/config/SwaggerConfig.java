package com.example.XPTO_controle_financeiro.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;

import java.util.List;

public class SwaggerConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("XPTO Desafio - API de Gestão Financeira")
                        .description("API REST para controle de receitas e despesas de clientes. " +
                                "Sistema de gestão de contas e movimentações financeiras com relatórios de saldo e receita.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("XPTO Sistemas")
                                .email("contato@xpto.com.br"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8080")
                                .description("Servidor de Desenvolvimento"),
                        new Server()
                                .url("http://localhost:8080")
                                .description("Servidor de Produção")
                ));
    }
}
