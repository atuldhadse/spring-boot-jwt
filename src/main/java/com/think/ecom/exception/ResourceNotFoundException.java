package com.think.ecom.exception;

public class ResourceNotFoundException extends RuntimeException {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public ResourceNotFoundException(String message) {
		super(message);
	}

	public ResourceNotFoundException(String resourceType, Object id) {
		super(String.format("%s with id %s not found", resourceType, id));
	}
}