package com.agrisenegal.agrisenegal_api.auth.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;
import java.util.List;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfiguration {

    private final JwtAuthenticationFilter jwtAuthFilter;
    private final AuthenticationProvider authenticationProvider;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 1. Désactiver CSRF (indispensable pour les APIs REST avec JWT)
                .csrf(csrf -> csrf.disable())

                // 2. Activer la configuration CORS définie plus bas
                .cors(Customizer.withDefaults())

                // 3. Gestion des accès aux routes
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/v1/auth/**").permitAll() // Routes publiques (login/register)
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll() // Autorise les requêtes de pré-vérification du navigateur
                        .requestMatchers(HttpMethod.GET, "/api/v1/categories/**", "/api/v1/produits/**").permitAll()
                        .anyRequest().authenticated() // Tout le reste nécessite un Token
                )

                // 4. Gestion des erreurs d'accès (renvoie un JSON au lieu d'une page blanche)
                .exceptionHandling(ex -> ex.authenticationEntryPoint((request, response, authException) -> {
                    response.setStatus(401);
                    response.setContentType("application/json");
                    response.getWriter().write("{\"error\": \"Non autorisé\", \"message\": \"" + authException.getMessage() + "\"}");
                }))

                // 5. Mode Stateless (pas de session côté serveur, tout passe par le JWT)
                .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                // 6. Injection du provider et du filtre JWT
                .authenticationProvider(authenticationProvider)
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    /**
     * CONFIGURATION CORS POUR ANGULAR
     * Permet à http://localhost:4200 de communiquer avec l'API
     */
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();

        // Origines autorisées
        configuration.setAllowedOrigins(List.of("http://localhost:4200"));

        // Méthodes autorisées
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));

        // Headers autorisés (Indispensable pour envoyer le Token JWT)
        configuration.setAllowedHeaders(Arrays.asList("Authorization", "Content-Type", "X-Requested-With", "Accept"));

        // Autorise l'envoi de credentials (si tu utilises des cookies ou sessions plus tard)
        configuration.setAllowCredentials(true);

        // Expose les headers (permet au front de lire le header Authorization si besoin)
        configuration.setExposedHeaders(List.of("Authorization"));

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}