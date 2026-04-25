package com.DoctorPatientApp.Controller;

import com.DoctorPatientApp.DTO.AppointmentRequestDTO;
import com.DoctorPatientApp.Model.Patient;
import com.DoctorPatientApp.Service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patient")

public class PatientController {

    private final PatientService patientService;

    public PatientController(@Autowired PatientService patientService) {
        this.patientService = patientService;
    }

    @PostMapping("/create")
    public ResponseEntity<?> createPatient(@RequestBody Patient patient){
        try {
            return new ResponseEntity<>(patientService.create(patient), HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
    @GetMapping("/getall")
    public ResponseEntity<?> getAllPatients(){
        List<Patient> patientList = patientService.getPatients();
        return new ResponseEntity<>(patientList, HttpStatus.OK);
    }
    
    @PatchMapping("/request-appointment")
    public ResponseEntity<?> requestAppointment(@RequestBody AppointmentRequestDTO appointmentRequestDTO) {
        try {
            Patient patient = patientService.requestAppointment(
                appointmentRequestDTO.getPatientId(), 
                appointmentRequestDTO.getDoctorId()
            );
            return new ResponseEntity<>(patient, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
    
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deletePatientById(@PathVariable int id) {
        try {
            String message = patientService.deletePatientById(id);
            return new ResponseEntity<>(message, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
    
    @DeleteMapping("/delete")
    public ResponseEntity<?> deletePatientByName(@RequestParam String name) {
        try {
            String message = patientService.deletePatientByName(name);
            return new ResponseEntity<>(message, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

}
