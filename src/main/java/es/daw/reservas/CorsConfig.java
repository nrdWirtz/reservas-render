package es.daw.reservas;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {
    @Value("${app.cors.allowed-origin:}") String origin;
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        if (!origin.isBlank()) {
            registry.addMapping("/api/**")
                .allowedOrigins(origin.trim())
                .allowedMethods("GET")
                .allowedHeaders("Content-Type");
        }
    }
}
