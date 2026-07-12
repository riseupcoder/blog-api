package com.riseupcoder.blog.auth;

import org.springframework.http.ResponseCookie;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.riseupcoder.blog.auth.dto.request.LoginRequest;
import com.riseupcoder.blog.auth.dto.request.SignupRequest;
import com.riseupcoder.blog.auth.dto.response.AuthResponse;
import com.riseupcoder.blog.shared.exception.APIException;
import com.riseupcoder.blog.shared.security.BlogUserDetails;
import com.riseupcoder.blog.shared.security.jwt.JwtUtils;
import com.riseupcoder.blog.user.User;
import com.riseupcoder.blog.user.UserRepository;

@Service
public class AuthSeriveImpl implements AuthService {

	private final AuthenticationManager authenticationManager;

	private final UserDetailsService userDetailsService;

	private final PasswordEncoder passwordEncoder;

	private final UserRepository userRepository;

	private final JwtUtils jwtUtils;

	public AuthSeriveImpl(AuthenticationManager authenticationManager, UserDetailsService userDetailsService,
			JwtUtils jwtUtils, UserRepository userRepository, PasswordEncoder passwordEncoder) {
		this.authenticationManager = authenticationManager;
		this.userDetailsService = userDetailsService;
		this.passwordEncoder = passwordEncoder;
		this.userRepository = userRepository;
		this.jwtUtils = jwtUtils;
	}

	@Override
	public String authenticate(LoginRequest loginRequest) {

		Authentication authentication = authenticationManager
			.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.email(), loginRequest.password()));

		BlogUserDetails blogUserDetails = (BlogUserDetails) authentication.getPrincipal();

		ResponseCookie cookie = jwtUtils.generateJwtCookie(blogUserDetails);

		return cookie.toString();
	}

	@Override
	@Transactional
	public String registerUser(SignupRequest signupRequest) {
		if (userRepository.existsByName(signupRequest.userName()))
			throw new APIException("Username already taken.");

		if (userRepository.existsByEmail(signupRequest.email()))
			throw new APIException("email already exists");

		User user = new User(signupRequest.userName(), signupRequest.email(),
				passwordEncoder.encode(signupRequest.password()));

		userRepository.save(user);

		return "user registered successfully.";
	}

}
