package com.doctorappointment.docappointment.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.doctorappointment.docappointment.entity.Departments;

public interface DepartmentRepository extends JpaRepository<Departments, Long> {

}
