package com.DoctorPatientApp.Controller;

import com.DoctorPatientApp.DTO.AppointmentApprovalDTO;
import com.DoctorPatientApp.DTO.AppointmentCompletionDTO;
import com.DoctorPatientApp.DTO.PatientAssignmentDTO;
import com.DoctorPatientApp.Model.Doctor;
import com.DoctorPatientApp.Service.DoctorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.ClientInfoStatus;
import java.util.List;

@RestController
@RequestMapping("/doctor")
public class DoctorController {
    private final DoctorService doctorService;
    public DoctorController(DoctorService doctorService){
        this.doctorService=doctorService;
    }
    @PostMapping("/create")
    public ResponseEntity<?> postEndpoint(@RequestBody Doctor doctor) throws Exception {
        Doctor savedDoctor =doctorService.create(doctor);
        return new ResponseEntity<>(savedDoctor, HttpStatus.CREATED);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> InvalidDoctor(Exception ex){
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }
    @GetMapping("/getall")
    public ResponseEntity<?> getEndpoint(){
        List<Doctor> doctorList = doctorService.getDoctors();
            return new ResponseEntity<>(doctorList,HttpStatus.ACCEPTED);
        }
    
    @PatchMapping("/{doctorId}/assign-patients")
    public ResponseEntity<?> assignPatientsToDoctor(@PathVariable int doctorId, @RequestBody PatientAssignmentDTO patientAssignmentDTO) {
        try {
            Doctor doctor = doctorService.assignPatientsToDoctor(doctorId, patientAssignmentDTO.getPatientNames());
            return new ResponseEntity<>(doctor, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
    
    @PatchMapping("/approve-appointment")
    public ResponseEntity<?> approveAppointment(@RequestBody AppointmentApprovalDTO appointmentApprovalDTO) {
        try {
            var patient = doctorService.approveAppointment(
                appointmentApprovalDTO.getDoctorId(), 
                appointmentApprovalDTO.getPatientId()
            );
            return new ResponseEntity<>(patient, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
    
    @PatchMapping("/complete-appointment")
    public ResponseEntity<?> completeAppointment(@RequestBody AppointmentCompletionDTO appointmentCompletionDTO) {
        try {
            var patient = doctorService.completeAppointment(
                appointmentCompletionDTO.getDoctorId(), 
                appointmentCompletionDTO.getPatientId()
            );
            return new ResponseEntity<>(patient, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
    
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteDoctorById(@PathVariable int id) {
        try {
            String message = doctorService.deleteDoctorById(id);
            return new ResponseEntity<>(message, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
    
    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteDoctorByName(@RequestParam String name) {
        try {
            String message = doctorService.deleteDoctorByName(name);
            return new ResponseEntity<>(message, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
    }
