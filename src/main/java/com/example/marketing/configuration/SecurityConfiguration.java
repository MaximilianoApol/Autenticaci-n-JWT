package com.example.marketing.configuration;

import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import lombok.RequiredArgsConstructor;

import java.util.List;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
@SecurityScheme(
		name = "bearerAuth",
		type = SecuritySchemeType.HTTP,
		bearerFormat = "JWT",
		scheme = "bearer",
		description = "JWT Authentication"
)
public class SecurityConfiguration {

	private final AuthenticationProvider authenticationProvider;
	private final JwtAuthenticationFilter jwtAuthenticationFilter;

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		http
				.csrf(csrf -> csrf.disable())

				// activar CORS, lo que llama a corsConfigurationSource()
				.cors(withDefaults())

				.sessionManagement(session ->
						session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
				)

				.authorizeHttpRequests(auth -> auth
						// Endpoints públicos
						.requestMatchers(
								"/api/v1/auth/**",
								"/api/v1/users/login",
								"/api/v1/users/register",  // ← Público para registro
								"/swagger-ui/**",
								"/swagger-ui.html",
								"/v3/api-docs/**",
								"/doc/**"
						).permitAll()

						// Rutas con roles
						.requestMatchers("/api/v1/authors/**")
						.hasAnyRole("ADMIN", "USER")

						// Otros endpoints de users (que NO sean login/register)
						.requestMatchers("/api/v1/users/**")
						.hasRole("ADMIN")

						.anyRequest().authenticated()
				)

				.authenticationProvider(authenticationProvider)
				.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

		return http.build();
	}

	@Bean
	public CorsConfigurationSource corsConfigurationSource() {

		CorsConfiguration config = new CorsConfiguration();

		// para desarrollo, dejarlo abierto
		config.setAllowedOrigins(List.of(
				"http://localhost:3000",
				"http://localhost:4200",
				"http://localhost:8080",
				"http://127.0.0.1:8080"
		));

		config.setAllowedMethods(List.of(
				"GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS"
		));

		config.setAllowedHeaders(List.of(
				"Authorization",
				"Content-Type",
				"Accept"
		));

		config.setExposedHeaders(List.of("Authorization"));

		config.setAllowCredentials(false); // NO usamos cookies, solo JWT por header

		config.setMaxAge(3600L);

		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/**", config);

		return source;
	}
}