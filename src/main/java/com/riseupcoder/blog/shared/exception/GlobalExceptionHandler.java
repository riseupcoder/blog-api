package com.riseupcoder.blog.shared.exception;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Order(Ordered.HIGHEST_PRECEDENCE)
@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ProblemDetail> handleMethodArgumentNotValid(MethodArgumentNotValidException e) {
		Map<String, String> fieldErrors = new HashMap<>();

		e.getBindingResult().getAllErrors().forEach(err -> {
			String fieldName = ((FieldError) err).getField();
			String message = err.getDefaultMessage();
			fieldErrors.put(fieldName, message);
		});

		ProblemDetail pd = createProblemDetail(HttpStatus.BAD_REQUEST, "Validation Failed", e.getMessage());

		pd.setProperty("errors", fieldErrors);

		return new ResponseEntity<>(pd, HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ProblemDetail> handleResourceNotFound(ResourceNotFoundException e) {

		ProblemDetail pd = createProblemDetail(HttpStatus.NOT_FOUND, "Resource Not Found", e.getMessage());

		return new ResponseEntity<>(pd, HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(APIException.class)
	public ResponseEntity<ProblemDetail> handleAPIException(APIException e) {

		ProblemDetail pd = createProblemDetail(HttpStatus.BAD_REQUEST, "API Error", e.getMessage());

		return new ResponseEntity<>(pd, HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(BadCredentialsException.class)
	public ResponseEntity<ProblemDetail> handleBadCredentials(BadCredentialsException e) {

		ProblemDetail pd = createProblemDetail(HttpStatus.UNAUTHORIZED, "Incorrect username or password",
				e.getMessage());

		return new ResponseEntity<>(pd, HttpStatus.UNAUTHORIZED);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ProblemDetail> handleException(Exception e) {

		ProblemDetail pd = createProblemDetail(HttpStatus.INTERNAL_SERVER_ERROR, "Internal server error",
				e.getMessage());

		return new ResponseEntity<>(pd, HttpStatus.INTERNAL_SERVER_ERROR);
	}

	// ------------------------------- Utils -----------------------------------------
	private ProblemDetail createProblemDetail(HttpStatus status, String title, String detail) {
		ProblemDetail pd = ProblemDetail.forStatus(status);

		pd.setTitle(title);
		pd.setDetail(detail);
		pd.setProperty("timestamp", Instant.now());
		pd.setProperty("success", false);
		return pd;
	}

}
