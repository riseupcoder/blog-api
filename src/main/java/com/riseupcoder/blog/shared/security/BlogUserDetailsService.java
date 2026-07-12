package com.riseupcoder.blog.shared.security;

import org.jspecify.annotations.NonNull;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.riseupcoder.blog.user.User;
import com.riseupcoder.blog.user.UserRepository;

public class BlogUserDetailsService implements UserDetailsService {

	private final UserRepository userRepository;

	public BlogUserDetailsService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	@Override
	public @NonNull UserDetails loadUserByUsername(@NonNull String email) throws UsernameNotFoundException {

		User user = userRepository.findByEmail(email)
			.orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));

		return new BlogUserDetails(user);
	}

}
