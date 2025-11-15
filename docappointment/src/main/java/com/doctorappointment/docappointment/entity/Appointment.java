package com.doctorappointment.docappointment.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "appointments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String patientName;
    private String email;
    private String phone;

    @Column(length = 1000)
    private String message;

    private String status = "BOOKED"; // Default

    private LocalDateTime createdAt = LocalDateTime.now();
    
    private LocalDateTime scheduledAt; 

    // Link to department
    @ManyToOne
    @JoinColumn(name = "department_id")
    private Departments department;

    // Link to doctor
    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private Doctors doctor;

    // Link to user (patient)
    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Users patient;
}
