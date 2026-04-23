package com.DoctorPatientApp.Controller;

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
    }
