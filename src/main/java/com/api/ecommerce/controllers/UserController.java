package com.api.ecommerce.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.api.ecommerce.dtos.ResponseUserDTO;
import com.api.ecommerce.dtos.UserDTO;
import com.api.ecommerce.security.CurrentUserInformation;
import com.api.ecommerce.services.UserService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

@RestController
@RequestMapping("/api/users")
public class UserController {
	
	private final UserService userService;
	
	@Autowired
	public UserController(UserService userService) {
		super();
		this.userService = userService;
	}
/*
---------------------------------------------------------------------------------------------------------------------------------------------------
															COMMON ENDPOINTS
---------------------------------------------------------------------------------------------------------------------------------------------------
*/
	@PostMapping("/register")
	public ResponseEntity<ResponseUserDTO> createUser(@RequestBody @Valid UserDTO userDTO)
	{
		ResponseUserDTO createdUser = userService.createUser(userDTO);
		return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
	}
	
	@GetMapping("/profile")
	public ResponseEntity<ResponseUserDTO> getProfile()
	{
		CurrentUserInformation userInfo =  (CurrentUserInformation) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		ResponseUserDTO userDTO = userService.getProfile(userInfo.getId());
		return ResponseEntity.ok(userDTO);
	}
	
	@PatchMapping("/profile")
	public ResponseEntity<ResponseUserDTO> updateProfile(@RequestBody UserDTO userDTO)
	{
		CurrentUserInformation userInfo =  (CurrentUserInformation) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		ResponseUserDTO updatedUserDTO = userService.updateProfile(userDTO,userInfo.getId());
		return ResponseEntity.ok(updatedUserDTO);
	}
	
	@DeleteMapping("/delete")
	public ResponseEntity<?> deleteUser()
	{
		CurrentUserInformation userInfo =  (CurrentUserInformation) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		userService.deleteUser(userInfo.getId());
		return ResponseEntity.noContent().build();
	}
/*
---------------------------------------------------------------------------------------------------------------------------------------------------
															ADMIN ONLY ENDPOINTS
---------------------------------------------------------------------------------------------------------------------------------------------------
*/
	
	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping
	public ResponseEntity<?> getAllUsers(@RequestParam(required=false) Long id,@RequestParam(required=false) String username)
	{
		Object response = null;
		if(id!=null && (username!=null && !username.isBlank())) 	response = userService.getUserByIdAndUsername(id, username);
		else if(id!=null) 			   	response = userService.getUserById(id);
		else if(username!=null && !username.isBlank()) 	   	response = userService.getUserByUsername(username);
		else 						   	response = userService.getAllUsers();
		
		return ResponseEntity.ok(response);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping
	public ResponseEntity<List<ResponseUserDTO>> createAllUsers(@RequestBody @NotEmpty(message = "List must not be empty") 
																			List<@Valid UserDTO> userDTOList)
	{
		List<ResponseUserDTO> createdUserList = userService.createAllUsers(userDTOList);
		return ResponseEntity.status(HttpStatus.CREATED).body(createdUserList);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteUserById(@PathVariable Long id)
	{
		userService.deleteUser(id);
		return ResponseEntity.noContent().build();
	}
}
