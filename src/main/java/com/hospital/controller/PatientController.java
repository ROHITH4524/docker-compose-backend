package com.hospital.controller;

import com.hospital.dto.ApiResponse;
import com.hospital.dto.PatientRequest;
import com.hospital.entity.Patient;
import com.hospital.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class PatientController {
    
    @Autowired
    private PatientRepository patientRepository;
    
    @GetMapping("/patients")
    public ResponseEntity<ApiResponse> getAllPatients() {
        try {
            List<Patient> patients = patientRepository.findAllByOrderByDateDesc();
            return ResponseEntity.ok(ApiResponse.success("Patients retrieved successfully", patients));
        } catch (Exception e) {
            return ResponseEntity.ok(ApiResponse.error("Failed to retrieve patients: " + e.getMessage()));
        }
    }
    
    @PostMapping("/patients/add")
    public ResponseEntity<ApiResponse> addPatient(@RequestBody PatientRequest patientRequest) {
        try {
            Patient patient = new Patient(
                patientRequest.getName(),
                patientRequest.getAge(),
                patientRequest.getGender(),
                patientRequest.getDisease(),
                patientRequest.getDoctor(),
                patientRequest.getDate()
            );
            
            Patient savedPatient = patientRepository.save(patient);
            return ResponseEntity.ok(ApiResponse.success("Patient added successfully", savedPatient));
        } catch (Exception e) {
            return ResponseEntity.ok(ApiResponse.error("Failed to add patient: " + e.getMessage()));
        }
    }
}
