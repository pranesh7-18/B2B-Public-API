package com.api.ecommerce.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.api.ecommerce.dtos.ResponseUserDTO;
import com.api.ecommerce.dtos.UserDTO;
import com.api.ecommerce.exceptions.ResourceNotFoundException;
import com.api.ecommerce.models.CartEntity;
import com.api.ecommerce.models.UserEntity;
import com.api.ecommerce.repositories.UserRepository;
import com.api.ecommerce.utils.UserMapperUtil;


@Service
public class UserService {
	
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;

	@Autowired
	public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		super();
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}
/*
---------------------------------------------------------------------------------------------------------------------------------------------------
															ALL ROLE SERVICES
---------------------------------------------------------------------------------------------------------------------------------------------------
*/
	public ResponseUserDTO createUser(UserDTO userDTO)
	{
		userDTO.setPassword(passwordEncoder.encode(userDTO.getPassword()));//encode the password before storing in DB
		
		UserEntity userEntity = UserMapperUtil.toEntity(userDTO);//create a userEntity
		
		userEntity.setCart(new CartEntity(userEntity)); //create a empty cart for new user
		
		UserEntity createdUser = userRepository.save(userEntity);//this saves cart as well due to (cascade = CascadeType.ALL, orphanRemoval = true)
		ResponseUserDTO responseUserDTO = UserMapperUtil.toDTO(createdUser);
				
		return responseUserDTO;
	}
	
	public ResponseUserDTO getProfile(Long userId) {
		// TODO Auto-generated method stub
		UserEntity userEntity = userRepository.findByIdOptimized(userId).orElseThrow(()->new ResourceNotFoundException("User with id "+userId+" does not exist"));
		ResponseUserDTO responseUserDTO = UserMapperUtil.toDTO(userEntity);
		return responseUserDTO;
	}
	
	public ResponseUserDTO updateProfile(UserDTO userDTO, Long userId) {
		UserEntity userEntity = userRepository.findByIdOptimized(userId).orElseThrow(()->new ResourceNotFoundException("User with id "+userId+" does not exist"));
		
		if(userDTO.getName()!=null && !userDTO.getName().isBlank()) userEntity.setName(userDTO.getName());
		if(userDTO.getUsername()!=null && !userDTO.getUsername().isBlank()) userEntity.setUsername(userDTO.getUsername());
		if(userDTO.getPassword()!=null && !userDTO.getPassword().isBlank()) userEntity.setPassword(userDTO.getPassword());
		if(userDTO.getEmail()!=null && !userDTO.getEmail().isBlank()) userEntity.setEmail(userDTO.getEmail());
		if(userDTO.getPhone()!=null && userDTO.getPhone().length()==10) userEntity.setPhone(userDTO.getPhone());
		
		UserEntity updatedUser = userRepository.save(userEntity);
		ResponseUserDTO responseUserDTO = UserMapperUtil.toDTO(updatedUser);
		return responseUserDTO;
	}
	
	public void deleteUser(Long userId)
	{
		//automatically deletes cart and orders as well due to cascade = CascadeType.ALL, orphanRemoval = true
		int rowsAffected = userRepository.deleteByIdOptimized(userId);
		if(rowsAffected==0) throw new ResourceNotFoundException("User with id "+userId+" does not exist");
	}
	
/*
---------------------------------------------------------------------------------------------------------------------------------------------------
															ADMIN ONLY SERVICES
---------------------------------------------------------------------------------------------------------------------------------------------------
*/
	
	public List<ResponseUserDTO> getAllUsers()
	{
		List<UserEntity> userList = userRepository.findAllOptimized();
		List<ResponseUserDTO> responseUserDTOList = UserMapperUtil.toDTO(userList);
		return responseUserDTOList;
	}
	
	public ResponseUserDTO getUserByIdAndUsername(Long id,String username)
	{
		UserEntity userEntity = userRepository.findByIdAndUsername(id,username).orElseThrow(()->new ResourceNotFoundException("User with id "+id+" and username "+username+" not found"));
		ResponseUserDTO userDTO = UserMapperUtil.toDTO(userEntity);
		return userDTO;
	}
	
	public ResponseUserDTO getUserById(Long id)
	{
		UserEntity userEntity = userRepository.findByIdOptimized(id).orElseThrow(()->new ResourceNotFoundException("User with id "+id+" not found"));
		ResponseUserDTO userDTO = UserMapperUtil.toDTO(userEntity);
		return userDTO;
	}
	
	public ResponseUserDTO getUserByUsername(String username)
	{
		UserEntity userEntity = userRepository.findByUsername(username).orElseThrow(()->new ResourceNotFoundException("User with username "+username+" not found"));
		ResponseUserDTO userDTO = UserMapperUtil.toDTO(userEntity);
		return userDTO;
	}
	
	public List<ResponseUserDTO> createAllUsers(List<UserDTO> userDTOList)
	{
		List<UserEntity> userList = UserMapperUtil.toEntity(userDTOList);
		for(UserEntity user : userList) 
		{
			user.setPassword(passwordEncoder.encode(user.getPassword()));
			user.setCart(new CartEntity(user));
		}
		List<UserEntity> createdUserList = userRepository.saveAll(userList);
		List<ResponseUserDTO> responseUserDTOList= UserMapperUtil.toDTO(createdUserList);
		
		return responseUserDTOList;
	}
}
