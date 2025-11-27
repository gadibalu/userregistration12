package org.in.get.service;

import org.in.get.dto.UserDto;
import org.in.get.exception.UserNotExist;
import org.in.get.mapper.UserMapper;
import org.in.get.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class UserServiceimpl implements UserService{
	@Autowired
	public UserRepository repo;


	

	@Override
	public UserDto get(int uid) throws UserNotExist {
		// TODO Auto-generated method stub
		if(repo.findById(uid).isEmpty()) {
			throw new UserNotExist("data not found");
		}
		return UserMapper.converttoDto(repo.findById(uid).get());
		
	}

}
