package com.riseupcoder.blog.auth;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.riseupcoder.blog.auth.dto.request.LoginRequest;
import com.riseupcoder.blog.auth.dto.request.SignupRequest;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

	private final AuthService authService;

	public AuthController(AuthService authService) {
		this.authService = authService;
	}

	@PostMapping("/login")
	public ResponseEntity<String> login(@Valid @RequestBody LoginRequest loginRequest) {
		String cookie = authService.authenticate(loginRequest);
		return ResponseEntity.ok().header(HttpHeaders.SET_COOKIE, cookie).body(cookie);
	}

	@PostMapping("/register")
	public ResponseEntity<String> register(@RequestBody SignupRequest signupRequest) {
		String status = authService.registerUser(signupRequest);
		return new ResponseEntity<>(status, HttpStatus.CREATED);
	}

}
