package com.doctorappointment.docappointment.Service;

import java.util.List;

import com.doctorappointment.docappointment.bean.DoctorRequest;

public interface DoctorService {

	DoctorRequest createDoctor(DoctorRequest doctorDTO);

	DoctorRequest getDoctorById(Long id);

	List<DoctorRequest> getAllDoctors();

	List<DoctorRequest> getDoctorsByDepartment(Long departmentId);

	DoctorRequest updateDoctor(Long id, DoctorRequest doctorDTO);

	void deleteDoctor(Long id);
	
	

}
