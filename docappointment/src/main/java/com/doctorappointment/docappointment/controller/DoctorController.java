package com.doctorappointment.docappointment.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.doctorappointment.docappointment.Service.DoctorService;
import com.doctorappointment.docappointment.bean.DoctorRequest;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class DoctorController {

    private final DoctorService doctorService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> createDoctor(@RequestBody DoctorRequest doctorDTO) {
        try {
        	DoctorRequest createdDoctor = doctorService.createDoctor(doctorDTO);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Doctor created successfully");
            response.put("data", createdDoctor);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getDoctorById(@PathVariable Long id) {
        try {
        	DoctorRequest doctorDTO = doctorService.getDoctorById(id);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", doctorDTO);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
        }
    }

    @GetMapping
    public ResponseEntity<?> getAllDoctors() {
        try {
            List<DoctorRequest> doctors = doctorService.getAllDoctors();
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", doctors);
            response.put("count", doctors.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    @GetMapping("/department/{departmentId}")
    public ResponseEntity<?> getDoctorsByDepartment(@PathVariable Long departmentId) {
        try {
            List<DoctorRequest> doctors = doctorService.getDoctorsByDepartment(departmentId);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", doctors);
            response.put("count", doctors.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> updateDoctor(@PathVariable Long id, @RequestBody DoctorRequest doctorDTO) {
        try {
        	DoctorRequest updatedDoctor = doctorService.updateDoctor(id, doctorDTO);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Doctor updated successfully");
            response.put("data", updatedDoctor);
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
    public ResponseEntity<?> deleteDoctor(@PathVariable Long id) {
        try {
            doctorService.deleteDoctor(id);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Doctor deleted successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
        }
    }
}