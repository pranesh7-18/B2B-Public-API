package com.api.ecommerce.configs;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.api.ecommerce.security.JwtFilter;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig {
	
	
	private final JwtFilter jwtFilter;
	
	@Autowired
	public WebSecurityConfig(JwtFilter jwtFilter) {
		super();
		this.jwtFilter = jwtFilter;
	}
	
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception
	{
		http.authorizeHttpRequests((request)->{
			request
			.requestMatchers("/api/users/register").permitAll()
			.requestMatchers("/auth/login").permitAll()
			.requestMatchers("/api/products/**").permitAll() //user or vendor endpoints are applied in method level (open controller to see it)
															//users can see products without account just like real time(so only permitall),
															//but just see further actions ensure authentication and authorization by @PreAuthorize method level security
			.requestMatchers("/api/cart/**").hasRole("USER")
			.requestMatchers("/api/orders/**").hasRole("USER")
			.requestMatchers("/api/users/profile").authenticated()
			.requestMatchers("/api/users/delete").authenticated()
			.requestMatchers("/api/vendors/**").authenticated() //user or vendor endpoints are applied in method level (open controller to see it) 
			.anyRequest().permitAll();
			;
		})
		.csrf((csrf)->csrf.disable())
		.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
		.addFilterBefore(jwtFilter,UsernamePasswordAuthenticationFilter.class)
		;
		
		return http.build();
	}


	@Bean
	public PasswordEncoder passwordEncoder()
	{
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public AuthenticationProvider daoAuthenticationProvider(UserDetailsService customUserDetailsService,
															PasswordEncoder bCryptpasswordEncoder) {
		
		DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider(customUserDetailsService);
		daoAuthenticationProvider.setPasswordEncoder(bCryptpasswordEncoder);
		
		return daoAuthenticationProvider;
	}
	
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationProvider daoAuthenticationProvider) {
		return new ProviderManager(List.of(daoAuthenticationProvider));
	}
}
