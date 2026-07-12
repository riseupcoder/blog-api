package com.riseupcoder.blog.shared.security.jwt;

import java.io.IOException;

import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;

import com.riseupcoder.blog.shared.security.BlogUserDetails;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AuthTokenFilter extends OncePerRequestFilter {

	private final JwtUtils jwtUtils;

	private static final Logger logger = LoggerFactory.getLogger(AuthTokenFilter.class);

	private final UserDetailsService userDetailsService;

	public AuthTokenFilter(JwtUtils jwtUtils, UserDetailsService userDetailsService) {
		this.jwtUtils = jwtUtils;
		this.userDetailsService = userDetailsService;
	}

	@Override
	protected void doFilterInternal(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response,
			@NonNull FilterChain filterChain) throws ServletException, IOException {
		logger.debug("AuthTokenFilter called for URI: {}", request.getRequestURI());

		try {
			String token = jwtUtils.getJwtFromCookie(request);
			if (token != null && jwtUtils.validateJwtToken(token)) {
				String userName = jwtUtils.getUserNameFromJWTToken(token);
				BlogUserDetails userDetails = (BlogUserDetails) userDetailsService.loadUserByUsername(userName);
				UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(userDetails, null,
						userDetails.getAuthorities());

				auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
				SecurityContextHolder.getContext().setAuthentication(auth);
				logger.debug("Roles from JWT: {}", userDetails.getAuthorities());
			}
		}
		catch (Exception e) {
			logger.error("cannot set user authentication: {}", e.getMessage());
		}
		filterChain.doFilter(request, response);
	}

}
