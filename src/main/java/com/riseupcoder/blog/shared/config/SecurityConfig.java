package com.riseupcoder.blog.shared.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.riseupcoder.blog.shared.security.BlogUserDetailsService;
import com.riseupcoder.blog.shared.security.jwt.AuthTokenFilter;
import com.riseupcoder.blog.shared.security.jwt.JwtUtils;
import com.riseupcoder.blog.user.UserRepository;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

	@Bean
	public SecurityFilterChain customSecurityFilterChain(HttpSecurity http, AuthTokenFilter jwAuthTokenFilter)
			throws Exception {
		http.authorizeHttpRequests(auth -> auth.requestMatchers(HttpMethod.GET, "/api/v1/posts/**")
			.permitAll()
			.requestMatchers(HttpMethod.POST, "/api/v1/auth/**")
			.permitAll()
			.requestMatchers(HttpMethod.GET, "/api/v1/categories/**")
			.permitAll()
			.requestMatchers(HttpMethod.GET, "/api/v1/tags/**")
			.permitAll()
			.anyRequest()
			.authenticated())

			.csrf(c -> c.disable())

			.sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
			.addFilterBefore(jwAuthTokenFilter, UsernamePasswordAuthenticationFilter.class);

		return http.build();
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration config) {
		return config.getAuthenticationManager();
	}

	@Bean
	public UserDetailsService userDetailsService(UserRepository userRepository) {
		return new BlogUserDetailsService(userRepository);
	}

	@Bean
	public AuthTokenFilter jwAuthTokenFilter(JwtUtils jwtUtils, UserDetailsService userDetailsService) {
		return new AuthTokenFilter(jwtUtils, userDetailsService);
	}

}
