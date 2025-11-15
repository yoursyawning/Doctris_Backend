package com.doctorappointment.docappointment.Service;

import java.util.List;

import com.doctorappointment.docappointment.bean.AppointmentRequest;

public interface AppointmentService {

	AppointmentRequest createAppointment(AppointmentRequest appointmentDTO);

	AppointmentRequest getAppointmentById(Long id);

	List<AppointmentRequest> getAllAppointments();

	List<AppointmentRequest> getAppointmentsByPatient(Long patientId);

	List<AppointmentRequest> getAppointmentsByDoctor(Long doctorId);

	AppointmentRequest updateAppointment(Long id, AppointmentRequest appointmentDTO);

	AppointmentRequest updateAppointmentStatus(Long id, String status);

	boolean isSlotAvailable(Long doctorId, String scheduledAt);

	void deleteAppointment(Long id);

}
