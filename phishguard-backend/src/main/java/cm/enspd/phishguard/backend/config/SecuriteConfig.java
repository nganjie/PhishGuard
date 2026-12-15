package cm.enspd.phishguard.backend.config;

import cm.enspd.phishguard.backend.commun.ErreurApi;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.oauth2.server.resource.web.BearerTokenResolver;
import org.springframework.security.oauth2.server.resource.web.DefaultBearerTokenResolver;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.io.IOException;
import java.util.List;

/**
 * Sécurité (cahier des charges, section 3.8) : JWT sans session, contrôle d'accès par rôle.
 * Public : connexion, analyse d'une URL ou d'un message, documentation de l'API.
 * ANALYSTE et DEVELOPPEUR : alertes, historique, consultation des politiques.
 * DEVELOPPEUR seul : dépôt et activation des versions, listes noires.
 */
@Configuration
public class SecuriteConfig {

    /** Le flux SSE est ouvert par EventSource, qui ne peut pas envoyer d'en-tête : jeton accepté en paramètre. */
    static final String FLUX_ALERTES = "/api/v1/alertes/flux";

    @Bean
    SecurityFilterChain chaine(HttpSecurity http, ServiceJeton jetons, ObjectMapper json) throws Exception {
        AuthenticationEntryPoint nonAuthentifie = (req, rep, e) ->
                ecrire(rep, json, HttpServletResponse.SC_UNAUTHORIZED,
                        ErreurApi.de("NON_AUTHENTIFIE", "Authentification requise (jeton absent, invalide ou expiré)"));
        AccessDeniedHandler refuse = (req, rep, e) ->
                ecrire(rep, json, HttpServletResponse.SC_FORBIDDEN,
                        ErreurApi.de("ACCES_REFUSE", "Votre rôle ne permet pas cette action"));

        http.csrf(c -> c.disable())
            .cors(Customizer.withDefaults())
            .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .headers(h -> h.contentSecurityPolicy(c -> c.policyDirectives(
                    "default-src 'self'; script-src 'self' 'unsafe-inline'; style-src 'self' 'unsafe-inline'; "
                    + "img-src 'self' data:; font-src 'self' data:; worker-src 'self' blob:; connect-src 'self'; "
                    + "frame-ancestors 'none'")))
            .authorizeHttpRequests(a -> a
                .requestMatchers(HttpMethod.POST, "/api/v1/auth/login").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/v1/analyse").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/v1/analyse/message").permitAll()
                .requestMatchers(HttpMethod.GET, "/", "/index.html", "/favicon.svg", "/css/**", "/js/**",
                        "/webjars/**").permitAll()
                .requestMatchers("/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html",
                        "/actuator/health/**", "/error").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/v1/politiques/versions",
                        "/api/v1/politiques/versions/*/activer", "/api/v1/listes-noires").hasRole("DEVELOPPEUR")
                .requestMatchers(HttpMethod.POST, "/api/v1/propositions").hasRole("ANALYSTE")
                .requestMatchers(HttpMethod.PUT, "/api/v1/propositions/*").hasRole("ANALYSTE")
                .requestMatchers(HttpMethod.PATCH, "/api/v1/propositions/*/statut").hasRole("DEVELOPPEUR")
                .requestMatchers("/api/v1/**").hasAnyRole("ANALYSTE", "DEVELOPPEUR")
                .anyRequest().denyAll())
            .oauth2ResourceServer(o -> o
                .jwt(j -> j.decoder(jetons.decodeur()).jwtAuthenticationConverter(convertisseurRoles()))
                .bearerTokenResolver(resolveurJeton())
                .authenticationEntryPoint(nonAuthentifie)
                .accessDeniedHandler(refuse))
            .exceptionHandling(e -> e.authenticationEntryPoint(nonAuthentifie).accessDeniedHandler(refuse));
        return http.build();
    }

    @Bean
    PasswordEncoder encodeurMotDePasse() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    CorsConfigurationSource sourceCors(ProprietesPhishGuard proprietes) {
        CorsConfiguration c = new CorsConfiguration();
        c.setAllowedOrigins(proprietes.securite().originesAutorisees());
        c.setAllowedMethods(List.of("GET", "POST", "PATCH", "OPTIONS"));
        c.setAllowedHeaders(List.of("Authorization", "Content-Type"));
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/api/**", c);
        return source;
    }

    private static JwtAuthenticationConverter convertisseurRoles() {
        JwtGrantedAuthoritiesConverter roles = new JwtGrantedAuthoritiesConverter();
        roles.setAuthoritiesClaimName(ServiceJeton.CLAIM_ROLE);
        roles.setAuthorityPrefix("ROLE_");
        JwtAuthenticationConverter c = new JwtAuthenticationConverter();
        c.setJwtGrantedAuthoritiesConverter(roles);
        return c;
    }

    private static BearerTokenResolver resolveurJeton() {
        DefaultBearerTokenResolver entete = new DefaultBearerTokenResolver();
        DefaultBearerTokenResolver enteteOuParametre = new DefaultBearerTokenResolver();
        enteteOuParametre.setAllowUriQueryParameter(true);
        return req -> FLUX_ALERTES.equals(req.getRequestURI())
                ? enteteOuParametre.resolve(req) : entete.resolve(req);
    }

    private static void ecrire(HttpServletResponse rep, ObjectMapper json, int statut, ErreurApi erreur)
            throws IOException {
        rep.setStatus(statut);
        rep.setContentType(MediaType.APPLICATION_JSON_VALUE);
        rep.setCharacterEncoding("UTF-8");
        json.writeValue(rep.getOutputStream(), erreur);
    }
}
