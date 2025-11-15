package com.doctorappointment.docappointment.bean;

import com.doctorappointment.docappointment.entity.Users;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {

	    private String name;
	    private String email;
	    private String password;
	    private String phone;
	    private Users.Role role;
}
