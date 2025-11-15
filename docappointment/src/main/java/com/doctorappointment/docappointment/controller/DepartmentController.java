package com.doctorappointment.docappointment.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.doctorappointment.docappointment.Service.DepartmentService;
import com.doctorappointment.docappointment.bean.DepartmentRequest;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/departments")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class DepartmentController {

    private final DepartmentService departmentService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> createDepartment(@RequestBody DepartmentRequest departmentDTO) {
        try {
            DepartmentRequest createdDepartment = departmentService.createDepartment(departmentDTO);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Department created successfully");
            response.put("data", createdDepartment);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
        }
    }

    @GetMapping("/getbyid/{id}")
    public ResponseEntity<?> getDepartmentById(@PathVariable Long id) {
        try {
        	DepartmentRequest departmentDTO = departmentService.getDepartmentById(id);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", departmentDTO);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
        }
    }

    @GetMapping
    public ResponseEntity<?> getAllDepartments() {
        try {
            List<DepartmentRequest> departments = departmentService.getAllDepartments();
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", departments);
            response.put("count", departments.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> updateDepartment(@PathVariable Long id, @RequestBody DepartmentRequest departmentDTO) {
        try {
        	DepartmentRequest updatedDepartment = departmentService.updateDepartment(id, departmentDTO);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Department updated successfully");
            response.put("data", updatedDepartment);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteDepartment(@PathVariable Long id) {
        try {
            departmentService.deleteDepartment(id);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Department deleted successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
        }
    }
}