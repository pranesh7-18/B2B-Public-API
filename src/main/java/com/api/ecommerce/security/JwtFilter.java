package com.api.ecommerce.security;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.api.ecommerce.services.JwtService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {
	
	private final JwtService jwtService;
	
	@Autowired
	public JwtFilter(JwtService jwtService) {
		super();
		this.jwtService = jwtService;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		String authHeader = request.getHeader("Authorization");
		try 
		{
			if(authHeader!=null && authHeader.startsWith("Bearer ")) 
			{
				
				String token = authHeader.substring(7);
				if(SecurityContextHolder.getContext().getAuthentication()==null && token!=null && jwtService.validateToken(token)) 
				{
					String username = jwtService.extractUsername(token);
					Long id = jwtService.extractId(token);
					String role = jwtService.extractRole(token);
					CurrentUserInformation userInfo = new CurrentUserInformation(username,id,role);
					
					Authentication authentication = new UsernamePasswordAuthenticationToken(
							userInfo,
							null,
							Collections.singleton(new SimpleGrantedAuthority("ROLE_"+userInfo.getRole().toUpperCase()))
							);
					SecurityContextHolder.getContext().setAuthentication(authentication);
				}
			} 
		} catch(Exception e) {
			response.setContentType("application/json");
			response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

			PrintWriter writer = response.getWriter();
			
			writer.println("{\"timestamp\": \""+LocalDateTime.now()+"\",");
			writer.println("\"status\": \""+HttpStatus.UNAUTHORIZED.value()+"\",");
			writer.println("\"error\": \"Unauthorized\",");
			
			String message = e.getMessage();
		    if (message == null) message="";
		    else message.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "\\r").replace("\t", "\\t");
			
			writer.println("\"message\": \""+message+"\",");
			writer.println("\"path\": \""+request.getRequestURI()+"\"}");
 
			return;
		}
		
		filterChain.doFilter(request, response);
	}

}
