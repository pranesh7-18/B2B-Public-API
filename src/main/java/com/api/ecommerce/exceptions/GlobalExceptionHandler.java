package com.api.ecommerce.exceptions;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.mapping.PropertyReferenceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(NoResourceFoundException.class)
	public ResponseEntity<?> handleNoResourceFoundException(NoResourceFoundException e,HttpServletRequest request)
	{
    	Map<String,Object> response = new LinkedHashMap<>();
    	response.put("timestamp",LocalDateTime.now());
    	response.put("status",HttpStatus.NOT_FOUND.value());
    	response.put("error","Not Found");
    	response.put("message",e.getMessage());
    	response.put("path", request.getRequestURI());
    	
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}
	
    @ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<?> handleResourceNotFound(ResourceNotFoundException e, HttpServletRequest request)
	{
    	Map<String,Object> response = new LinkedHashMap<>();
    	response.put("timestamp",LocalDateTime.now());
    	response.put("status",HttpStatus.NOT_FOUND.value());
    	response.put("error","Not Found");
    	response.put("message",e.getMessage());
    	response.put("path", request.getRequestURI());
    	
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}
    
    @ExceptionHandler(ResourceConflictException.class)
    public ResponseEntity<?> handleResourceConflict(ResourceConflictException e, HttpServletRequest request)
	{
    	Map<String,Object> response = new LinkedHashMap<>();
    	response.put("timestamp",LocalDateTime.now());
    	response.put("status",HttpStatus.CONFLICT.value());
    	response.put("error","Conflict");
    	response.put("message",e.getMessage());
    	response.put("path", request.getRequestURI());
    	
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}
    
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<?> handleDataIntegrityViolationException(DataIntegrityViolationException e,WebRequest request)
    {
    	Map<String,Object> response = new LinkedHashMap<>();
    	response.put("timestamp",LocalDateTime.now());
    	response.put("status",HttpStatus.CONFLICT.value());
    	response.put("error","Conflict");
    	response.put("message", e.getMessage());
    	
    	return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleMethodArgumentNotValidException(MethodArgumentNotValidException e,WebRequest request)
    {
    	Map<String,Object> response = new LinkedHashMap<>();
    	response.put("timestamp",LocalDateTime.now());
    	response.put("status", HttpStatus.BAD_REQUEST.value());
    	response.put("error","Bad Request");
    	
    	Map<String,String> details = new LinkedHashMap<>();
    	e.getBindingResult().getFieldErrors().forEach((error)-> {
    		details.putIfAbsent(error.getField(),error.getDefaultMessage());
    	});
    	response.put("details",details);
    	
    	return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
    
    @ExceptionHandler(HandlerMethodValidationException.class)
    public ResponseEntity<?> handleHandlerMethodValidationException(HandlerMethodValidationException e,WebRequest request)
    {
    	Map<String,Object> response= new LinkedHashMap<>();
    	response.put("timestamp",LocalDateTime.now());
    	response.put("status", HttpStatus.BAD_REQUEST.value());
    	response.put("error","Bad Request");
    	
    	Map<String,String> details = new LinkedHashMap<>();
    	e.getAllErrors().forEach((error)-> {
    		if(error instanceof FieldError fieldError) {
    			details.putIfAbsent(fieldError.getField(), fieldError.getDefaultMessage());
    		}
    		else {
    			details.putIfAbsent("message",error.getDefaultMessage());
    		}
    	});
    	response.put("details", details);
    	
    	return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
    
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<?> handleMethodArgumentTypeMismatchException(MethodArgumentTypeMismatchException e,HttpServletRequest request)
    {
    	Map<String,Object> response = new LinkedHashMap<>();
    	response.put("timestamp",LocalDateTime.now());
    	response.put("status", HttpStatus.BAD_REQUEST.value());
    	response.put("error","Bad Request");
        response.put("message", "Invalid value for parameter '" + e.getName() + "': expected type " + e.getRequiredType().getSimpleName());
        response.put("path", request.getRequestURI());
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
    
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<?> handleHttpMessageNotReadableException(HttpMessageNotReadableException e,HttpServletRequest request)
    {
    	Map<String,Object> response = new LinkedHashMap<>();
    	response.put("timestamp",LocalDateTime.now());
    	response.put("status", HttpStatus.BAD_REQUEST.value());
    	response.put("error","Bad Request");
        response.put("message", e.getMessage());
        response.put("path", request.getRequestURI());
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
    
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<?> handleHttpRequestMethodNotSupportedException(HttpRequestMethodNotSupportedException e,HttpServletRequest request)
    {
    	Map<String,Object> response = new LinkedHashMap<>();
    	response.put("timestamp",LocalDateTime.now());
    	response.put("status", HttpStatus.METHOD_NOT_ALLOWED.value());
    	response.put("error","Method Not Allowed");
    	response.put("message","Method '"+e.getMethod()+"' is not supported.");
    	response.put("path",request.getRequestURI());
    	
    	return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).body(response);
    }
    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<?> handleBadCredentialsException(BadCredentialsException e,HttpServletRequest request)
    {
    	Map<String,Object> response = new LinkedHashMap<>();
    	response.put("timestamp",LocalDateTime.now());
    	response.put("status", HttpStatus.UNAUTHORIZED.value());
    	response.put("error","Unauthorized");
    	response.put("message","Invalid credentials");
    	response.put("path",request.getRequestURI());
    	
    	return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<?> handleIllegalArgumentException(IllegalArgumentException e,HttpServletRequest request)
    {
    	Map<String,Object> response = new LinkedHashMap<>();
    	response.put("timestamp",LocalDateTime.now());
    	response.put("status", HttpStatus.BAD_REQUEST.value());
    	response.put("error","Bad Request");
    	response.put("message",e.getMessage());
    	response.put("path",request.getRequestURI());
    	
    	return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
    @ExceptionHandler(PropertyReferenceException.class)
    public ResponseEntity<?> handlePropertyReferenceException(PropertyReferenceException e,HttpServletRequest request)
    {
    	Map<String,Object> response = new LinkedHashMap<>();
    	response.put("timestamp",LocalDateTime.now());
    	response.put("status", HttpStatus.BAD_REQUEST.value());
    	response.put("error","Bad Request");
    	response.put("message",e.getMessage());
    	response.put("path",request.getRequestURI());
    	
    	return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
    @ExceptionHandler(AuthorizationDeniedException.class)
    public ResponseEntity<?> handleAuthorizationDeniedException(AuthorizationDeniedException e,HttpServletRequest request)
    {
    	Map<String,Object> response = new LinkedHashMap<>();
    	response.put("timestamp",LocalDateTime.now());
    	response.put("status", HttpStatus.FORBIDDEN.value());
    	response.put("error","Forbidden");
    	response.put("message",e.getMessage());
    	response.put("path",request.getRequestURI());
    	
    	return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
    }
    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<?> handleAuthenticationException(AuthenticationException e,HttpServletRequest request)
    {
    	Map<String,Object> response = new LinkedHashMap<>();
    	response.put("timestamp",LocalDateTime.now());
    	response.put("status", HttpStatus.UNAUTHORIZED.value());
    	response.put("error","Unauthorized");
    	response.put("message",e.getMessage());
    	response.put("path",request.getRequestURI());
    	
    	return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }
}
