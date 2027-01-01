package com.kh.semi.configuration;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.kh.semi.configuration.filter.JwtFilter;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

	private final JwtFilter jwtFilter;
	
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) {
		/*return http.formLogin(t -> t.disable())
				   .formLogin(AbstractHttpConfigurer::disable) //이걸 많이 씀 ,한번쓰는데 변수명 짓기 싫어!
				   .httpBasic(basic->basic.disable())
				   .httpBasic(AbstractHttpConfigurer::disable)
				   .csrf(c->c.disable())
				   .csrf(AbstractHttpConfigurer::disable)
				   .build();
			*/
		return http
				   .formLogin(AbstractHttpConfigurer::disable)
		           .httpBasic(AbstractHttpConfigurer::disable)
		           .csrf(AbstractHttpConfigurer::disable)
		           .cors(Customizer.withDefaults())
		           .authorizeHttpRequests(requests -> {
		        	   requests.requestMatchers(HttpMethod.POST, "/api/members", "/api/auth/login").permitAll();
		        	   requests.requestMatchers("/swagger-ui/**", "/swagger-ui.html", "/v3/api-docs/**").permitAll();
		        	   requests.requestMatchers("/api/admin").hasAuthority("ROLE_ADMIN");
		        	   requests.requestMatchers("/error").permitAll(); //에러 확인을 쉽게하기 위해서
		        	   
		        	   requests.requestMatchers(HttpMethod.GET,"/api/boards/**", "/uploads/**", "/api/comments","/api/chat").permitAll();
		        	  // requests.requestMatchers(HttpMethod.PATCH,"/api/boards/**", "/uploads/**", "/api/comments").permitAll();
		        	  // requests.requestMatchers(HttpMethod.DELETE,"/api/boards/**", "/uploads/**", "/api/comments").permitAll();
		        	   requests.anyRequest().authenticated();
		           }).exceptionHandling(e -> e.authenticationEntryPoint(
		        		   new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)))
		           .sessionManagement(manager -> 
		        		   	 manager.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
		           .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
		           .build();
		
	
	
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) {
		return authConfig.getAuthenticationManager();
	}
	@Bean
	public CorsConfigurationSource corsConfigurationSource() {
		CorsConfiguration configuration = new CorsConfiguration();
		configuration.setAllowedOrigins(List.of("http://localhost:5173", "http://localhost:5174"));
		configuration.setAllowedMethods(List.of("POST", "GET", "PATCH", "DELETE", "PUT", "OPTIONS"));
		configuration.setAllowedHeaders(List.of("Authorization", "Content-Type"));
		configuration.setAllowCredentials(true); //쿠키보낼때
		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/**", configuration);
		return source;
		
	}
}