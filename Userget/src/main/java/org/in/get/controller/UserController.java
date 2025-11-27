package org.in.get.controller;

import org.in.get.dto.UserDto;
import org.in.get.exception.UserNotExist;
import org.in.get.mapper.UserMapper;
import org.in.get.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
	@Autowired
	public UserService service;
	@GetMapping("/get{uid}")
	public ResponseEntity<Object> get(@PathVariable int uid) throws UserNotExist{
	UserDto	gt=service.get(uid);
		
		return ResponseEntity.status(HttpStatus.OK).body(gt);
		
	}

}
