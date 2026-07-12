package com.riseupcoder.blog.auth;

import com.riseupcoder.blog.auth.dto.request.LoginRequest;
import com.riseupcoder.blog.auth.dto.request.SignupRequest;

public interface AuthService {

	String authenticate(LoginRequest loginRequest);

	String registerUser(SignupRequest signupRequest);

}
