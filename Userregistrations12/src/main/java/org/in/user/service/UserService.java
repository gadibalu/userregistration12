package org.in.user.service;

import org.in.user.dto.UserDto;
import org.in.user.exception.UserAlreadyExist;

public interface UserService {
	public UserDto create(UserDto dto) throws UserAlreadyExist;

}
