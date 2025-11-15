package com.doctorappointment.docappointment.ServiceImpl;

import com.doctorappointment.docappointment.Service.DoctorService;
import com.doctorappointment.docappointment.bean.DoctorRequest;
import com.doctorappointment.docappointment.entity.Departments;
import com.doctorappointment.docappointment.entity.Doctors;
import com.doctorappointment.docappointment.repository.DepartmentRepository;
import com.doctorappointment.docappointment.repository.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;
    private final DepartmentRepository departmentRepository;

    @Override
    public DoctorRequest createDoctor(DoctorRequest doctorDTO) {
        Departments department = departmentRepository.findById(doctorDTO.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + doctorDTO.getDepartmentId()));

        Doctors doctor = Doctors.builder()
                .profileimg(doctorDTO.getProfileimg())
                .name(doctorDTO.getName())
                .rating(doctorDTO.getRating())
                .address(doctorDTO.getAddress())
                .charges(doctorDTO.getCharges())
                .bio(doctorDTO.getBio())
                .availability(doctorDTO.getAvailability())
                .department(department)
                .build();

        Doctors savedDoctor = doctorRepository.save(doctor);
        return convertToDTO(savedDoctor);
    }

    @Override
    @Transactional(readOnly = true)
    public DoctorRequest getDoctorById(Long id) {
        Doctors doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found with id: " + id));
        return convertToDTO(doctor);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DoctorRequest> getAllDoctors() {
        return doctorRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<DoctorRequest> getDoctorsByDepartment(Long departmentId) {
        Departments department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + departmentId));

        return doctorRepository.findByDepartment(department).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public DoctorRequest updateDoctor(Long id, DoctorRequest doctorDTO) {
        Doctors doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found with id: " + id));

        if (doctorDTO.getProfileimg() != null) {
            doctor.setProfileimg(doctorDTO.getProfileimg());
        }
        if (doctorDTO.getName() != null) {
            doctor.setName(doctorDTO.getName());
        }
        if (doctorDTO.getRating() != null) {
            doctor.setRating(doctorDTO.getRating());
        }
        if (doctorDTO.getAddress() != null) {
            doctor.setAddress(doctorDTO.getAddress());
        }
        if (doctorDTO.getCharges() != null) {
            doctor.setCharges(doctorDTO.getCharges());
        }
        if (doctorDTO.getBio() != null) {
            doctor.setBio(doctorDTO.getBio());
        }
        if (doctorDTO.getAvailability() != null) {
            doctor.setAvailability(doctorDTO.getAvailability());
        }
        if (doctorDTO.getDepartmentId() != null) {
            Departments department = departmentRepository.findById(doctorDTO.getDepartmentId())
                    .orElseThrow(() -> new RuntimeException("Department not found"));
            doctor.setDepartment(department);
        }

        Doctors updatedDoctor = doctorRepository.save(doctor);
        return convertToDTO(updatedDoctor);
    }

    @Override
    public void deleteDoctor(Long id) {
        if (!doctorRepository.existsById(id)) {
            throw new RuntimeException("Doctor not found with id: " + id);
        }
        doctorRepository.deleteById(id);
    }

    private DoctorRequest convertToDTO(Doctors doctor) {
        return DoctorRequest.builder()
                .id(doctor.getId())
                .profileimg(doctor.getProfileimg())
                .name(doctor.getName())
                .rating(doctor.getRating())
                .address(doctor.getAddress())
                .charges(doctor.getCharges())
                .bio(doctor.getBio())
                .availability(doctor.getAvailability())
                .departmentId(doctor.getDepartment().getId())
                .departmentName(doctor.getDepartment().getName())
                .build();
    }
}