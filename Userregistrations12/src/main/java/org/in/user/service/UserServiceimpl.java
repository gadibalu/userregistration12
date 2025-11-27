package org.in.user.service;


import org.in.user.dto.UserDto;
import org.in.user.exception.UserAlreadyExist;
import org.in.user.mapper.UserMapper;
import org.in.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceimpl implements UserService {
	@Autowired
	public UserRepository repo;

	@Override
	public UserDto create(UserDto dto) throws UserAlreadyExist {
		if(repo.findById(dto.getUid()).isPresent()) {
			throw new UserAlreadyExist("data is found:"+dto.getUid());
			
		}
	return UserMapper.converttoDto(repo.save(UserMapper.converttoEntity(dto)));
	}

}
