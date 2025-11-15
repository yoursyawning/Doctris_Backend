package com.doctorappointment.docappointment.bean;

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
public class DoctorRequest {
	
	private Long id;
	private String name;
	private String profileimg;
	private String rating;
	private String address;
	private String charges;
	private String bio;
	private String availability;
	
	 private Long departmentId;
	    private String departmentName;

}
