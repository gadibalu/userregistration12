package org.in.user.controller;

import org.in.user.dto.UserDto;
import org.in.user.exception.UserAlreadyExist;
import org.in.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
	@Autowired
	public UserService service;
	@PostMapping("/create")
	public ResponseEntity<Object> create(@RequestBody UserDto dto) throws UserAlreadyExist{
	UserDto	add=service.create(dto);
	return ResponseEntity.status(HttpStatus.CREATED).body(add);
	}
	

}
