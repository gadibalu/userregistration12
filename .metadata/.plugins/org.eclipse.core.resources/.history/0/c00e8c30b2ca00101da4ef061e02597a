package org.in.user.mapper;

import org.in.user.dto.UserDto;
import org.in.user.entity.UserEntity;

public class UserMapper {
	
	public static UserEntity converttoEntity(UserDto dto) {
		return new UserEntity(dto.getUid(),dto.getUname(),dto.getUddress());
	}
	
	public static UserDto converttoDto(UserEntity e) {
		return new UserDto(e.getUid(),e.getUname(),e.getUaddress());
	}

}
