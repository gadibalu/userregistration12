package org.in.update.mapper;

import org.in.update.dto.UserDto;
import org.in.update.entity.UserEntity;

public class UserMapper {
	
	public static UserEntity converttoEntity(UserDto dto) {
		return new UserEntity(dto.getUid(),dto.getUname(),dto.getUddress());
	}
	
	public static UserDto converttoDto(UserEntity e) {
		return new UserDto(e.getUid(),e.getUname(),e.getUaddress());
	}

}
