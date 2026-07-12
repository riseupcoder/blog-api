package com.riseupcoder.blog.auth.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LoginRequest(

		@NotBlank(message = "username is required") @Size(max = 30,
				message = "username cannot exceed 30 characters.") @Email(
						message = "please provide a valid mail address") String email,

		@NotBlank(message = "password is required.") @Size(max = 100,
				message = "password cannot exceed 100 characters.") String password) {

}
