package com.doctorappointment.docappointment.bean;

import java.time.LocalDateTime;

import com.doctorappointment.docappointment.entity.Users;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRequest {
	
	private Long id;
	private String name;
	private String email;
	private String phone;
	private LocalDateTime CreatedAt;
	private Users.Role role;

}
