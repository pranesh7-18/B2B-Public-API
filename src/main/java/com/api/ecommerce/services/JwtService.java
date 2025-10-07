package com.api.ecommerce.services;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.api.ecommerce.security.CustomUserDetails;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {
	
	private final String SECRET_KEY_STRING ;
	private final SecretKey SECRET_KEY ;
	
	public JwtService() {
		super();
		this.SECRET_KEY_STRING = System.getProperty("SECRET_KEY");
		this.SECRET_KEY  = Keys.hmacShaKeyFor(SECRET_KEY_STRING.getBytes());
		
	}

	public String generateToken(UserDetails userDetails) {
		
		CustomUserDetails user = (CustomUserDetails) userDetails;
		
		return Jwts.builder()
					.subject(userDetails.getUsername())
					.issuedAt(new Date())
					.claim("id",user.getUser().getId())
					.claim("role",user.getUser().getRole())
					.expiration(new Date(System.currentTimeMillis() + 1000*60*60))
					.signWith(SECRET_KEY, Jwts.SIG.HS256)
					.compact();
	}
	
	public boolean validateToken(String token) {
		
		//this will throw run time exceptions if jwt is expired,invalid or any ,so if exception isn't thrown then token is valid
		@SuppressWarnings("unused")
		String username = Jwts.parser()
							  .verifyWith(SECRET_KEY)
							  .build()
							  .parseSignedClaims(token) //here is exceptions thrown for invalid,malformed,expired token etc...
							  .getPayload()
							  .getSubject();
		
		//if no exception is thrown then only this line is reached so token is already valid return true
		return true;
	}
	
	public String extractUsername(String token) {
		String username = Jwts.parser()
				.verifyWith(SECRET_KEY)
				.build()
				.parseSignedClaims(token) //here is exceptions thrown for invalid,malformed,expired token etc...
				.getPayload()
				.getSubject();

		return username;
	}
	
	public Long extractId(String token)
	{
		Long id = Jwts.parser()
					.verifyWith(SECRET_KEY)
					.build()
					.parseSignedClaims(token) //here is exceptions thrown for invalid,malformed,expired token etc...
					.getPayload()
					.get("id", Long.class);
		return id;
	}
	
	public String extractRole(String token)
	{
		String role = Jwts.parser()
					.verifyWith(SECRET_KEY)
					.build()
					.parseSignedClaims(token) //here is exceptions thrown for invalid,malformed,expired token etc...
					.getPayload()
					.get("role", String.class);
		return role;
	}
	
}


