package com.api.ecommerce.configs;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

@Configuration
@EnableMethodSecurity //this only makes @PreAuthorize work
public class MethodSecurityConfig {
	//this class is responsible for making @PreAuthorize work by enabling method security
}
