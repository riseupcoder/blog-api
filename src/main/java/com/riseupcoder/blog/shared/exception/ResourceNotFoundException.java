package com.riseupcoder.blog.shared.exception;

import java.util.UUID;

public class ResourceNotFoundException extends RuntimeException {

	// private final String resource;
	// private final String fieldName;
	// private final UUID fieldId;

	public ResourceNotFoundException(String resource, String fieldName, UUID fieldId) {
		super(String.format("%s not found with %s: %s", resource, fieldName, fieldId));
		// this.resource = resource;
		// this.fieldName = fieldName;
		// this.fieldId = fieldId;
	}

}
