package com.javanauta.usuario;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.List;

@Configuration
public class CorsConfig {

    @Bean
    public CorsFilter corsFilter() {
        // 1️⃣ Definir a política CORS
        CorsConfiguration config = new CorsConfiguration();
        // origem do agendador‑tarefas (inclua porta!)
        config.setAllowedOrigins(List.of("http://localhost:8081"));
        // métodos que o cliente pode usar
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        // cabeçalhos que o cliente pode enviar (inclui Authorization)
        config.setAllowedHeaders(List.of("*"));
        // permite que o header Authorization seja enviado com credenciais
        config.setAllowCredentials(true);
        // tempo em segundos que o navegador pode cachear a resposta pré‑flight
        config.setMaxAge(3600L);

        // 2️⃣ Registrar a configuração para *todos* os caminhos
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);

        return new CorsFilter(source);
    }
}
