package com.doctorappointment.docappointment.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "doctors")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Doctors {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String profileimg;
    private String name;
    private String rating;
    private String address;
    private String charges;

    @Column(length = 1000)
    private String bio;

    // Each doctor belongs to one department
    @ManyToOne
    @JoinColumn(name = "department_id")
    private Departments department;

    // Each doctor can have multiple appointments
    @OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL)
    private List<Appointment> appointments;

    // Availability info (stored as text or JSON)
    @Column(columnDefinition = "TEXT")
    private String availability;
}
