package com.doctorappointment.docappointment.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.doctorappointment.docappointment.entity.Appointment;
import com.doctorappointment.docappointment.entity.Doctors;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
	
	List<Appointment> findByPatientId(Long patientId);
	List<Appointment> findByDoctorId(Long doctorId);
	
	 boolean existsByDoctorAndScheduledAt(Doctors doctor, LocalDateTime scheduledAt);
	 
	  // check overlapping appointments (simple)
	    List<Appointment> findByDoctorIdAndScheduledAtBetween(Long doctorId, LocalDateTime start, LocalDateTime end);

}
