package com.DoctorPatientApp.Controller;

import com.DoctorPatientApp.Model.Patient;
import com.DoctorPatientApp.Service.PatientService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patient")

public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @PostMapping("/create")
    public ResponseEntity<?> postEndpoint(@RequestBody Patient patient){
        return new ResponseEntity<>(patientService.create(patient), HttpStatus.CREATED);
    }
    @GetMapping("/getall")
    public ResponseEntity<?> getEndpoint(){
        List<Patient> patientList = patientService.getPatients();
        return new ResponseEntity<>(patientList,HttpStatus.ACCEPTED);
    }

}
