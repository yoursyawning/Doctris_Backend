package com.doctorappointment.docappointment.ServiceImpl;


import com.doctorappointment.docappointment.Service.DepartmentService;
import com.doctorappointment.docappointment.bean.DepartmentRequest;
import com.doctorappointment.docappointment.entity.Departments;
import com.doctorappointment.docappointment.repository.DepartmentRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    @Override
    public DepartmentRequest createDepartment(DepartmentRequest departmentDTO) {
        Departments department = Departments.builder()
                .name(departmentDTO.getName())
                .description(departmentDTO.getDescription())
                .build();

        Departments savedDepartment = departmentRepository.save(department);
        return convertToDTO(savedDepartment);
    }

    @Override
    @Transactional(readOnly = true)
    public DepartmentRequest getDepartmentById(Long id) {
        Departments department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + id));
        return convertToDTO(department);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DepartmentRequest> getAllDepartments() {
        return departmentRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public DepartmentRequest updateDepartment(Long id, DepartmentRequest departmentDTO) {
        Departments department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + id));

        if (departmentDTO.getName() != null) {
            department.setName(departmentDTO.getName());
        }
        if (departmentDTO.getDescription() != null) {
            department.setDescription(departmentDTO.getDescription());
        }

        Departments updatedDepartment = departmentRepository.save(department);
        return convertToDTO(updatedDepartment);
    }

    @Override
    public void deleteDepartment(Long id) {
        if (!departmentRepository.existsById(id)) {
            throw new RuntimeException("Department not found with id: " + id);
        }
        departmentRepository.deleteById(id);
    }

    private DepartmentRequest convertToDTO(Departments department) {
        return DepartmentRequest.builder()
                .Id(department.getId())
                .name(department.getName())
                .description(department.getDescription())
                .build();
    }
}