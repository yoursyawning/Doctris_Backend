package com.doctorappointment.docappointment.bean;

import java.time.LocalDateTime;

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
public class AppointmentRequest {
	
	    private Long id;
	    private String patientName;
	    private String email;
	    private String phone;
	    private String message;
	    private String status;
	    private LocalDateTime createdAt;
	    private String scheduledAt; // ISO format string
	    private Long patientId;
	    private Long doctorId;
	    private String doctorName;
	    private Long departmentId;
	    private String departmentName;
	    

}
