package com.nicolas.castielhealthcare.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * CORS configuration for the integration dashboard.
 *
 * Allows the local development frontend, a locally served static page,
 * the hosted GitHub Pages demo, and pages opened from the local file
 * system (which send a "null" origin) to call the backend endpoints.
 * The backend itself still runs locally; it is not publicly hosted.
 */
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOriginPatterns(
                        "http://localhost:5173",
                        "http://127.0.0.1:5500",
                        "https://niicolaas.github.io",
                        "null")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .maxAge(3600);
    }
}
