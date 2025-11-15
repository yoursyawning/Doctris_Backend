package com.doctorappointment.docappointment.Service;

import java.util.List;

import com.doctorappointment.docappointment.bean.DepartmentRequest;

public interface DepartmentService {

	DepartmentRequest createDepartment(DepartmentRequest departmentDTO);

	DepartmentRequest getDepartmentById(Long id);

	List<DepartmentRequest> getAllDepartments();

	DepartmentRequest updateDepartment(Long id, DepartmentRequest departmentDTO);

	void deleteDepartment(Long id);

}
