package com.api.ecommerce.utils;

import java.util.ArrayList;
import java.util.List;

import com.api.ecommerce.dtos.ResponseUserDTO;
import com.api.ecommerce.dtos.UserDTO;
import com.api.ecommerce.models.UserEntity;

public class UserMapperUtil {
	public static ResponseUserDTO toDTO(UserEntity userEntity)
	{
		return new ResponseUserDTO(
				userEntity.getId(),
				userEntity.getName(),
				userEntity.getUsername(),
				userEntity.getEmail(),
				userEntity.getPhone(),
				userEntity.getRole(),
				userEntity.getCreatedAt(),
				userEntity.getUpdatedAt()
				);
	}
	
	public static UserEntity toEntity(UserDTO userDTO)
	{
		return new UserEntity(
				userDTO.getName(),
				userDTO.getUsername(),
				userDTO.getPassword(),
				userDTO.getEmail(),
				userDTO.getPhone()
				);
	}

	public static List<ResponseUserDTO> toDTO(List<UserEntity> userList) {
		List<ResponseUserDTO> result = new ArrayList<>();
		for(UserEntity user: userList)
		{
			result.add(toDTO(user));
		}
		return result;
	}

	public static List<UserEntity> toEntity(List<UserDTO> userDTOList) {
		List<UserEntity> result = new ArrayList<>();
		for(UserDTO userDTO : userDTOList)
		{
			result.add(toEntity(userDTO));
		}
		return result;
	}
}
