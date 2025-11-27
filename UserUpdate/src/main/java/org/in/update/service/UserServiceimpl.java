package org.in.update.service;

import org.in.update.dto.UserDto;
import org.in.update.exeception.UserNotExist;
import org.in.update.mapper.UserMapper;
import org.in.update.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class UserServiceimpl implements UserService {
	@Autowired
	public UserRepository repo;

	@Override
	public UserDto update(int uid, UserDto dto) throws UserNotExist  {
		
		if(repo.findById(dto.getUid()).isPresent()) {
			throw new UserNotExist("data not found:"+dto.getUid());
		}
		// TODO Auto-generated method stub
		return UserMapper.converttoDto(repo.save(UserMapper.converttoEntity(dto)));
	}

}
