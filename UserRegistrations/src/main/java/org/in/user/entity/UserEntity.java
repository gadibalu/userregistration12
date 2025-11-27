package org.in.user.entity;

import org.springframework.data.annotation.Id;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
@ta
public class UserEntity {
	@Id
	private int uid;
	private String uname;
	private String uaddress;
	

}
