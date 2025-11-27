package org.in.get.mapper;

import org.in.get.dto.UserDto;
import org.in.get.entity.UserEntity;

public class UserMapper {
	
	public static UserEntity converttoEntity(UserDto dto) {
		return new UserEntity(dto.getUid(),dto.getUname(),dto.getUddress());
	}
	
	public static UserDto converttoDto(UserEntity e) {
		return new UserDto(e.getUid(),e.getUname(),e.getUaddress());
	}

}
