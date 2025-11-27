package org.in.update.controller;

import org.in.update.dto.UserDto;
import org.in.update.exeception.UserNotExist;
import org.in.update.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class UserController {
	@Autowired
	public UserService service;

	@PutMapping("/update{uid}")
	public ResponseEntity<Object> update(@RequestBody UserDto dto,@PathVariable int uid) throws UserNotExist{
		
	UserDto	add=service.update(uid, dto);
	return ResponseEntity.status(HttpStatus.ACCEPTED).body(add);
		
	}
}
