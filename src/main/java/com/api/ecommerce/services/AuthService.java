package com.api.ecommerce.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.api.ecommerce.dtos.LoginDTO;
import com.api.ecommerce.security.CustomUserDetails;

@Service
public class AuthService {
	
	private final AuthenticationManager authenticationManager;
	private final JwtService jwtService;

	@Autowired
	public AuthService(AuthenticationManager authenticationManager, JwtService jwtService) {
		super();
		this.authenticationManager = authenticationManager;
		this.jwtService = jwtService;
	}
	
	
	public String generateToken(LoginDTO loginDTO)
	{
		Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
																				loginDTO.getUsername(),
																				loginDTO.getPassword()
																				)
																			);
		CustomUserDetails customUserDetails = (CustomUserDetails) authentication.getPrincipal();
		String token = jwtService.generateToken(customUserDetails);
		
		return token;
	}
	
}
