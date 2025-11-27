package org.in.user.entity;





import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="users1")
public class UserEntity {

	@Id
	@Column(name="uid")
	private int uid;
	@Column(name="uname")
	private String uname;
	@Column(name="uaddress")
	private String uaddress;
	

}
