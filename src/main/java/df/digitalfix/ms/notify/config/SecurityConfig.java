package df.digitalfix.ms.notify.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(AbstractHttpConfigurer::disable)
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/actuator/health/**", "/actuator/info").permitAll() // Permitir salud pública
                // Entrega de mensajes de las colas: solo la llama ms-admin-queues por la red interna
                // digitalfix-net (el puerto 8083 no se publica y el BFF no enruta /internal/**).
                .requestMatchers("/internal/v1/notificaciones/**").permitAll()
                .requestMatchers("/api/v1/public/notificaciones/**").permitAll()
                .anyRequest().authenticated()
            );
        return http.build();
    }
}
