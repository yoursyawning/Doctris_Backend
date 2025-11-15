package com.doctorappointment.docappointment.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.doctorappointment.docappointment.entity.Departments;
import com.doctorappointment.docappointment.entity.Doctors;

public interface DoctorRepository extends JpaRepository<Doctors, Long> {
	
	List<Doctors> findByDepartment(Departments department);


}
