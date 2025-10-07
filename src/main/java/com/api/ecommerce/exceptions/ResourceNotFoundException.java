package com.api.ecommerce.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value=HttpStatus.NOT_FOUND) //Respond with 404 or not found if exception is not caught 
public class ResourceNotFoundException extends RuntimeException{

	private static final long serialVersionUID = -495054579706225172L;

	public ResourceNotFoundException(String message) {
		super(message);
	}	
}
