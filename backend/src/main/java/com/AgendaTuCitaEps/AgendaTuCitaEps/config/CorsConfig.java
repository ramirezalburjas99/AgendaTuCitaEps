package com.AgendaTuCitaEps.AgendaTuCitaEps.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    private static final Logger log = LoggerFactory.getLogger(CorsConfig.class);

    // Dominios EXTRA permitidos (por ejemplo el de Vercel), separados por coma.
    // Viene de la variable de entorno CORS_ALLOWED_ORIGINS (puede estar vacía).
    @Value("${app.cors.allowed-origins:}")
    private String extraOrigins;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        // Siempre se permite el frontend local
        List<String> origins = new ArrayList<>(List.of(
                "http://localhost:5173",
                "http://127.0.0.1:5173"));

        for (String o : extraOrigins.split(",")) {
            String limpio = o.trim();
            if (!limpio.isEmpty() && !origins.contains(limpio)) {
                origins.add(limpio);
            }
        }

        log.info("CORS permitido para: {}", origins);

        registry.addMapping("/api/**")
                .allowedOrigins(origins.toArray(new String[0]))
                .allowedMethods("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true);
    }
}

