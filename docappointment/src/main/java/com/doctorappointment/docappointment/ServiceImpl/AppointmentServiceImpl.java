package com.doctorappointment.docappointment.ServiceImpl;


import com.doctorappointment.docappointment.Service.AppointmentService;
import com.doctorappointment.docappointment.bean.AppointmentRequest;
import com.doctorappointment.docappointment.entity.Appointment;
import com.doctorappointment.docappointment.entity.Departments;
import com.doctorappointment.docappointment.entity.Doctors;
import com.doctorappointment.docappointment.entity.Users;
import com.doctorappointment.docappointment.repository.AppointmentRepository;
import com.doctorappointment.docappointment.repository.DepartmentRepository;
import com.doctorappointment.docappointment.repository.DoctorRepository;
import com.doctorappointment.docappointment.repository.UsersRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final UsersRepository usersRepository;
    private final DoctorRepository doctorRepository;
    private final DepartmentRepository departmentRepository;

    @Override
    public AppointmentRequest createAppointment(AppointmentRequest appointmentDTO) {
        Users patient = usersRepository.findById(appointmentDTO.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        Doctors doctor = doctorRepository.findById(appointmentDTO.getDoctorId())
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        Departments department = departmentRepository.findById(appointmentDTO.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));

        LocalDateTime scheduledDateTime = LocalDateTime.parse(appointmentDTO.getScheduledAt(), 
                DateTimeFormatter.ISO_LOCAL_DATE_TIME);

        // Check if slot is available
        if (appointmentRepository.existsByDoctorAndScheduledAt(doctor, scheduledDateTime)) {
            throw new RuntimeException("This time slot is already booked for the doctor");
        }

        Appointment appointment = Appointment.builder()
                .patientName(appointmentDTO.getPatientName())
                .email(appointmentDTO.getEmail())
                .phone(appointmentDTO.getPhone())
                .message(appointmentDTO.getMessage())
                .status(appointmentDTO.getStatus() != null ? appointmentDTO.getStatus() : "BOOKED")
                .scheduledAt(scheduledDateTime)
                .patient(patient)
                .doctor(doctor)
                .department(department)
                .build();

        Appointment savedAppointment = appointmentRepository.save(appointment);
        return convertToDTO(savedAppointment);
    }

    @Override
    @Transactional(readOnly = true)
    public AppointmentRequest getAppointmentById(Long id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found with id: " + id));
        return convertToDTO(appointment);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AppointmentRequest> getAllAppointments() {
        return appointmentRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<AppointmentRequest> getAppointmentsByPatient(Long patientId) {
        return appointmentRepository.findByPatientId(patientId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<AppointmentRequest> getAppointmentsByDoctor(Long doctorId) {
        return appointmentRepository.findByDoctorId(doctorId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public AppointmentRequest updateAppointment(Long id, AppointmentRequest appointmentDTO) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found with id: " + id));

        if (appointmentDTO.getPatientName() != null) {
            appointment.setPatientName(appointmentDTO.getPatientName());
        }
        if (appointmentDTO.getEmail() != null) {
            appointment.setEmail(appointmentDTO.getEmail());
        }
        if (appointmentDTO.getPhone() != null) {
            appointment.setPhone(appointmentDTO.getPhone());
        }
        if (appointmentDTO.getMessage() != null) {
            appointment.setMessage(appointmentDTO.getMessage());
        }
        if (appointmentDTO.getStatus() != null) {
            appointment.setStatus(appointmentDTO.getStatus());
        }
        if (appointmentDTO.getScheduledAt() != null) {
            LocalDateTime newScheduledTime = LocalDateTime.parse(appointmentDTO.getScheduledAt(), 
                    DateTimeFormatter.ISO_LOCAL_DATE_TIME);
            
            // Check if new slot is available
            if (!newScheduledTime.equals(appointment.getScheduledAt()) &&
                appointmentRepository.existsByDoctorAndScheduledAt(appointment.getDoctor(), newScheduledTime)) {
                throw new RuntimeException("This time slot is already booked");
            }
            appointment.setScheduledAt(newScheduledTime);
        }

        Appointment updatedAppointment = appointmentRepository.save(appointment);
        return convertToDTO(updatedAppointment);
    }

    @Override
    public AppointmentRequest updateAppointmentStatus(Long id, String status) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found with id: " + id));
        
        appointment.setStatus(status);
        Appointment updatedAppointment = appointmentRepository.save(appointment);
        return convertToDTO(updatedAppointment);
    }

    @Override
    public void deleteAppointment(Long id) {
        if (!appointmentRepository.existsById(id)) {
            throw new RuntimeException("Appointment not found with id: " + id);
        }
        appointmentRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean isSlotAvailable(Long doctorId, String scheduledAt) {
        Doctors doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
        
        LocalDateTime scheduledDateTime = LocalDateTime.parse(scheduledAt, 
                DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        
        return !appointmentRepository.existsByDoctorAndScheduledAt(doctor, scheduledDateTime);
    }

    private AppointmentRequest convertToDTO(Appointment appointment) {
        return AppointmentRequest.builder()
                .id(appointment.getId())
                .patientName(appointment.getPatientName())
                .email(appointment.getEmail())
                .phone(appointment.getPhone())
                .message(appointment.getMessage())
                .status(appointment.getStatus())
                .createdAt(appointment.getCreatedAt())
                .scheduledAt(appointment.getScheduledAt().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME))
                .patientId(appointment.getPatient().getId())
                .doctorId(appointment.getDoctor().getId())
                .doctorName(appointment.getDoctor().getName())
                .departmentId(appointment.getDepartment().getId())
                .departmentName(appointment.getDepartment().getName())
                .build();
    }
}