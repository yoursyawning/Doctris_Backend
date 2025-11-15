package com.doctorappointment.docappointment.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "departments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Departments {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String name;

    private String description;

    // One department can have many doctors
    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL)
    private List<Doctors> doctors;

    // One department can have many appointments
    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL)
    private List<Appointment> appointments;
}
