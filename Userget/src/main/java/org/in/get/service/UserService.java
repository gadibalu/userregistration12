package org.in.get.service;

import org.in.get.dto.UserDto;
import org.in.get.exception.UserNotExist;

public interface UserService {
	
	public UserDto get(int uid) throws UserNotExist;

}
